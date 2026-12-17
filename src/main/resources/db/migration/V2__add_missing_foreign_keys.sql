-- V2__add_missing_foreign_keys.sql

ALTER TABLE public.cart_items
    ADD CONSTRAINT fk_cart_user FOREIGN KEY (user_id)
        REFERENCES public.users (id) ON DELETE CASCADE,
    ADD CONSTRAINT fk_cart_book FOREIGN KEY (book_id)
        REFERENCES public.books (id) ON DELETE CASCADE;

ALTER TABLE public.sales
    ALTER COLUMN user_id SET NOT NULL,
    ADD CONSTRAINT fk_sales_user FOREIGN KEY (user_id)
        REFERENCES public.users (id) ON DELETE RESTRICT;

ALTER TABLE public.items_snapshot
    DROP CONSTRAINT IF EXISTS sale_fk,
    DROP CONSTRAINT IF EXISTS book__fk,
    ADD CONSTRAINT fk_snapshot_sale FOREIGN KEY (sale_id)
        REFERENCES public.sales (id) ON DELETE RESTRICT,
    ADD CONSTRAINT fk_snapshot_book FOREIGN KEY (item_id)
        REFERENCES public.books (id) ON DELETE RESTRICT;