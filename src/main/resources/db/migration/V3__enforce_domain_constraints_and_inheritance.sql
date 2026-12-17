ALTER TABLE public.books
    ADD COLUMN book_type character varying(20) NOT NULL DEFAULT 'PHYSICAL',
    ADD CONSTRAINT books_book_type_check CHECK (book_type IN ('PHYSICAL', 'DIGITAL')),
    ADD CONSTRAINT books_price_check CHECK (price >= 0),
    ADD CONSTRAINT books_loans_le_total_check CHECK (active_loans <= total_count),
    ADD CONSTRAINT books_id_type_unique UNIQUE (id, book_type);

ALTER TABLE public.physical_books
    ADD COLUMN book_type character varying(20) NOT NULL DEFAULT 'PHYSICAL'
        CHECK (book_type = 'PHYSICAL'),
    ADD CONSTRAINT physical_books_pages_check CHECK (pages > 0),
    DROP CONSTRAINT IF EXISTS book_id,
    ADD CONSTRAINT fk_physical_book_strict FOREIGN KEY (id, book_type)
        REFERENCES public.books (id, book_type) ON DELETE CASCADE ON UPDATE CASCADE;

ALTER TABLE public.digital_books
    ADD COLUMN book_type character varying(20) NOT NULL DEFAULT 'DIGITAL'
        CHECK (book_type = 'DIGITAL'),
    ADD CONSTRAINT digital_books_size_mb_check CHECK (size_mb > 0),
    DROP CONSTRAINT IF EXISTS book_id,
    ADD CONSTRAINT fk_digital_book_strict FOREIGN KEY (id, book_type)
        REFERENCES public.books (id, book_type) ON DELETE CASCADE ON UPDATE CASCADE;

ALTER TABLE public.sales
    ALTER COLUMN currency TYPE character varying(3),
    ALTER COLUMN currency SET NOT NULL,
    ALTER COLUMN status SET NOT NULL,
    ALTER COLUMN "timestamp" SET NOT NULL,
    ALTER COLUMN total TYPE numeric(12,2),
    ALTER COLUMN total SET NOT NULL,
    ADD CONSTRAINT sales_total_check CHECK (total >= 0),
    ADD CONSTRAINT sales_currency_check CHECK (currency ~ '^[A-Z]{3}$'),
    ADD CONSTRAINT sales_ext_tx_unique UNIQUE (external_transaction_id);

ALTER TABLE public.items_snapshot
    ALTER COLUMN price TYPE numeric(12,2),
    ADD CONSTRAINT snapshot_price_check CHECK (price >= 0),
    ADD CONSTRAINT snapshot_quantity_check CHECK (quantity >= 1);

ALTER TABLE public.cart_items
    ADD CONSTRAINT cart_price_check CHECK (price >= 0),
    ADD CONSTRAINT cart_currency_check CHECK (currency ~ '^[A-Z]{3}$'),
    ADD CONSTRAINT cart_book_type_check CHECK (book_type IN ('PHYSICAL', 'DIGITAL'));

CREATE UNIQUE INDEX idx_active_loan_per_user_book
    ON public.loans (user_id, book_id)
    WHERE state = 'ACTIVE';