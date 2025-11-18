INSERT INTO ad.post (id, title, body, image_key,
status, read_only, "pricing-store_id",
version, created_at, created_by, updated_at, updated_by)
VALUES
    (1, 'Test Post Title', 'Test post body content', '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',
    'PUBLISHED', true, 1,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (2, 'Test Post Title 2', 'Test post 2 body content', '8a47d0d4-bd10-4ee8-af8e-0c09632b8422',
    'PUBLISHED', true, 1,
     1, NOW(), 'test@mail.com', NULL, NULL);
