CREATE INDEX idx_loans_user_id ON public.loans (user_id);
CREATE INDEX idx_loans_book_id ON public.loans (book_id);
CREATE INDEX idx_cart_items_book_id ON public.cart_items (book_id);
CREATE INDEX idx_sales_user_id ON public.sales (user_id);
CREATE INDEX idx_items_snapshot_sale_id ON public.items_snapshot (sale_id);
CREATE INDEX idx_items_snapshot_item_id ON public.items_snapshot (item_id);