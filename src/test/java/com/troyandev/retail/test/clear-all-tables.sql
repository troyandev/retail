BEGIN;

-- Truncate all tables
DO
'
DECLARE
    table_name TEXT;
    schema_name TEXT;
BEGIN
    FOR table_name, schema_name IN
        SELECT tablename, schemaname
        FROM pg_tables
        WHERE schemaname NOT IN (''pg_catalog'', ''information_schema'',''public'') -- Exclude system schemas
    LOOP
        EXECUTE FORMAT(''TRUNCATE TABLE %I.%I CASCADE'', schema_name, table_name);
    END LOOP;
END;
';

COMMIT;