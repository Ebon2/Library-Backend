-- V5__security_hardening_and_audit_protection.sql

-- 1. Crear rol de aplicación con mínimos privilegios (sin permisos de DROP/ALTER)
DO $$
    BEGIN
        IF NOT EXISTS (SELECT FROM pg_catalog.pg_roles WHERE rolname = 'library_app_user') THEN
            CREATE ROLE library_app_user WITH LOGIN PASSWORD '${app_user_password}';
        END IF;
    END
$$;

GRANT CONNECT ON DATABASE library_db TO library_app_user;
GRANT USAGE ON SCHEMA public TO library_app_user;

-- Permisos CRUD normales en tablas operativas
GRANT SELECT, INSERT, UPDATE, DELETE ON
    public.books,
    public.physical_books,
    public.digital_books,
    public.users,
    public.loans,
    public.cart_items,
    public.event_publication,
    public.sales,
    public.items_snapshot
    TO library_app_user;

-- Permisos en secuencias (IDENTITY)
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO library_app_user;

-- 2. Seguridad en LOGS: Solo lectura e inserción (Append-Only)
GRANT SELECT, INSERT ON public.logs TO library_app_user;
REVOKE UPDATE, DELETE, TRUNCATE ON public.logs FROM library_app_user;

-- 3. Trigger de inmutabilidad en logs (defensa en profundidad)
CREATE OR REPLACE FUNCTION public.prevent_log_tampering()
    RETURNS trigger AS $$
BEGIN
    RAISE EXCEPTION 'Security Violation: Audit logs are immutable (% not allowed)', TG_OP;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_immutable_logs
    BEFORE UPDATE OR DELETE ON public.logs
    FOR EACH ROW
EXECUTE FUNCTION public.prevent_log_tampering();