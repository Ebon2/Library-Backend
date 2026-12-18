package com.rojas.library.users.application.service;

import com.rojas.library.users.application.port.in.AdminUserUseCase;
import com.rojas.library.users.application.port.in.UserAuthUseCase;
import com.rojas.library.users.application.port.in.UserUseCase;
import com.rojas.library.users.application.port.out.CurrentUserProvider;
import com.rojas.library.users.application.port.out.UserRepository;
import com.rojas.library.users.application.service.exception.EmailAlreadyExistsException;
import com.rojas.library.users.application.service.exception.UserIsNotAdminException;
import com.rojas.library.users.application.service.exception.UserNameAlreadyExistsException;
import com.rojas.library.users.application.service.exception.UserNotFoundException;
import com.rojas.library.users.application.view.AdminUserView;
import com.rojas.library.users.application.view.UserView;
import com.rojas.library.users.domain.User;
import com.rojas.library.users.domain.events.UserEvents;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class UserService implements UserUseCase, AdminUserUseCase, UserAuthUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserProvider currentUserProvider;
    private final ApplicationEventPublisher eventPublisher;

    public UserService(
            final UserRepository userRepository,
            final PasswordEncoder passwordEncoder,
            final CurrentUserProvider currentUserProvider,
            final ApplicationEventPublisher eventPublisher
    ) {
        this.userRepository      = userRepository;
        this.passwordEncoder     = passwordEncoder;
        this.currentUserProvider = currentUserProvider;
        this.eventPublisher      = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public UserView getByUserName(String username) {
        return userRepository
                .findByName(username)
                .map(this::toUserView)
                .orElseThrow(() -> new UserNotFoundException(username));
    }

    @Override
    public UserView register(
            String username,
            String email,
            String rawPassword
    ) {
        if (userRepository.existsByUsername(username))
            throw new UserNameAlreadyExistsException(username);

        if (userRepository.existsByEmail(email))
            throw new EmailAlreadyExistsException(email);

        var passwordHash = passwordEncoder.encode(rawPassword);
        var user = User.newUser(username, email, passwordHash);

        userRepository.saveUser(user);

        eventPublisher.publishEvent(
                UserEvents.createEvent(user.getId(), user.getUserName())
        );

        return this.toUserView(user);
    }

    @Override
    public UserView updatePassword(UUID id, String newPassword) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        var newPasswordHash = passwordEncoder.encode(newPassword);

        user.setPw(newPasswordHash);
        userRepository.updateUser(user);

        eventPublisher.publishEvent(
                UserEvents.updateEvent(
                        user.getId(), user.getUserName(), user.getId(),
                        Map.of("password", "if you read this, your soul is mine until the eternity")
                )
        );

        return this.toUserView(user);
    }

    @Override
    @Transactional(readOnly = true)
    public AdminUserView getUser(UUID id) {
        requireCurrentAdmin();
        return userRepository
                .findById(id)
                .map(this::toAdminUserView)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminUserView> getAllUsers() {
        requireCurrentAdmin();
        return userRepository
                .getAll()
                .stream()
                .map(this::toAdminUserView)
                .toList();
    }

    @Override
    public void deleteUser(UUID id) {
        requireCurrentAdmin();
        userRepository.deleteUser(id);
    }

    @Override
    public AdminUserView setAdmin(UUID id) {
        requireCurrentAdmin();
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.setAsAdmin();
        userRepository.updateUser(user);

        var adminProfile = currentUserProvider.getCurrentUser();

        eventPublisher.publishEvent(
                UserEvents.updateEvent(
                        adminProfile.getId(),
                        adminProfile.getUserName(),
                        user.getId(),
                        Map.of("isAdmin", true)
                )
        );

        return this.toAdminUserView(user);
    }

    @Override
    public AdminUserView removeAdmin(UUID id) {
        requireCurrentAdmin();
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.removeAsAdmin();
        userRepository.updateUser(user);

        var adminProfile = currentUserProvider.getCurrentUser();

        eventPublisher.publishEvent(
                UserEvents.updateEvent(
                        adminProfile.getId(),
                        adminProfile.getUserName(),
                        user.getId(),
                        Map.of("isAdmin", true)
                )
        );

        return this.toAdminUserView(user);
    }

    private UserView toUserView(User user) {
        return new UserView(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.isAdmin()
        );
    }

    private AdminUserView toAdminUserView(User user) {
        return new AdminUserView(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.isAdmin()
        );
    }

    @Override
    public void requireAdmin(UUID adminId) {
        if (!userRepository.isAdmin(adminId))
            throw new UserIsNotAdminException(adminId);
    }

    @Override
    public UUID getIdByUserName(String userName) {
        return this.getByUserName(userName).id();
    }

    @Override
    public UUID getCurrentUserId() {
        return this.currentUserProvider.getCurrentUser().getId();
    }

    public String getCurrentUserName() {
        return this.currentUserProvider.getCurrentUser().getUserName();
    }

    @Override
    public void requireCurrentAdmin() {
        requireAdmin(currentUserProvider.getCurrentUser().getId());
    }
}