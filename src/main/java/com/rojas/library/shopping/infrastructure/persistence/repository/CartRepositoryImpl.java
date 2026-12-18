package com.rojas.library.shopping.infrastructure.persistence.repository;

import com.rojas.library.shopping.application.port.out.CartRepository;
import com.rojas.library.shopping.domain.ShoppingCart;
import com.rojas.library.shopping.domain.ShoppingItem;
import com.rojas.library.shopping.domain.book.Book;
import com.rojas.library.shopping.infrastructure.persistence.entity.CartItemEntity;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class CartRepositoryImpl implements CartRepository {
    private final JpaCartRepository jpaCartRepository;

    public CartRepositoryImpl(final JpaCartRepository jpaCartRepository) {
        this.jpaCartRepository = jpaCartRepository;
    }

    @Override
    public void update(ShoppingCart cart) {
        var userId = cart.getUserId();

        var existingItems = jpaCartRepository.findAllById_UserId(userId);

        var currentIds = cart.getProducts().stream()
                .map(item -> new CartItemEntity.CartItemId(userId, item.getBook().id()))
                .collect(Collectors.toSet());

        var idsToDelete = existingItems.stream()
                .map(CartItemEntity::getId)
                .filter(id -> !currentIds.contains(id))
                .toList();

        if (!idsToDelete.isEmpty())
            jpaCartRepository.deleteAllByIdInBatch(idsToDelete);

        var entitiesToSave = this.toEntities(cart);

        if (!entitiesToSave.isEmpty())
            jpaCartRepository.saveAll(entitiesToSave);
    }

    @Override
    public boolean hasShoppingCartByUserId(UUID userId) {
        return jpaCartRepository.existsById_UserId(userId);
    }

    @Override
    public Optional<ShoppingCart> getCartByUserId(UUID userId) {
        var items = jpaCartRepository.findAllById_UserId(userId);

        if (items.isEmpty()) return Optional.empty();

        return Optional.of(this.toDomain(items));
    }

    @Override
    public @Unmodifiable List<UUID> getUserIdsByBookId(UUID bookId) {
        return jpaCartRepository
                .findUserIdsByBookId(bookId);
    }

    @Override
    public void create(ShoppingCart car) {
        var entities = toEntities(car);
        jpaCartRepository.saveAll(entities);
    }

    @Override
    public void removeBook(UUID bookId) {
        jpaCartRepository.deleteAllById_BookId(bookId);
    }

    @Contract("_ -> new")
    private ShoppingCart toDomain(List<CartItemEntity> cartItems) {
        return new ShoppingCart(
                cartItems.getFirst().getUserId(),
                cartItems.stream().map(this::toDomain).collect(Collectors.toCollection(HashSet::new))
        );
    }
    @Contract("_ -> new")
    private ShoppingItem toDomain(CartItemEntity entity) {
        return new ShoppingItem(
                this.toDomain(entity.getBookId(), entity.getBook()),
                entity.getQuantity()
        );
    }

    @Contract("_, _ -> new")
    private Book toDomain(UUID bookId, CartItemEntity.BookSnapshot entity) {
        return new Book(
                bookId,
                entity.title(),
                entity.price(),
                entity.bookType()
        );
    }
    @Contract(value = "_ -> new", pure = true)
    private @Unmodifiable List<CartItemEntity> toEntities(ShoppingCart cart) {
        return cart.getProducts()
                .stream()
                .map(item -> new CartItemEntity(
                        cart.getUserId(),
                        item.getBook().id(),
                        new CartItemEntity.BookSnapshot(
                                item.getBook().title(),
                                item.getBook().price(),
                                item.getBook().bookType()
                        ),
                        item.getQuantity()
                )).toList();

    }
}
