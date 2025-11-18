INSERT INTO ad.post (id, title, body, image_key,
status, read_only, "pricing-store_id",
version, created_at, created_by, updated_at, updated_by)
VALUES
    (1, 'Test Post Title', 'Test post body content', '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',
    'PUBLISHED', true, 1,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (2, 'Draft Post Title', 'Draft post body content', '8a47d0d4-bd10-4ee8-af8e-0c0a62b88432',
    'UNPUBLISHED', false, 1,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (3, 'Post Vegetables', 'Post Vegetables Description', '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',
    'PUBLISHED', true, 2,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (4, 'Post Fruits', 'Post Fruits Description', '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',
    'UNPUBLISHED', true, 2,
    1, NOW(), 'test@mail.com', NULL, NULL);
