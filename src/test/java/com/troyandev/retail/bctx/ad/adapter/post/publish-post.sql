INSERT INTO ad.post (id, title, body, image_key, status, read_only, "pricing-store_id",
version, created_at, created_by, updated_at, updated_by)
VALUES
    (1, 'Test Post Title', 'Test post body content', null, 'UNPUBLISHED', false, 1,
    1, NOW(), 'test@mail.com', NULL, NULL);