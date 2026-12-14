CREATE TABLE IF NOT EXISTS public.customers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    version INTEGER DEFAULT 1
);

INSERT INTO public.customers (id, name, email, version) OVERRIDING SYSTEM VALUE
VALUES (1, 'Juan Perez', 'juan.perez@example.com', 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO public.customers (id, name, email, version) OVERRIDING SYSTEM VALUE
VALUES (2, 'Maria Lopez', 'maria.lopez@example.com', 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO public.customers (id, name, email, version) OVERRIDING SYSTEM VALUE
VALUES (3, 'Carlos Morales', 'carlos.morales@example.com', 1)
ON CONFLICT (id) DO NOTHING;
