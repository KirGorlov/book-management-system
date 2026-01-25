ALTER TABLE users
    RENAME COLUMN is_blocked
        TO enabled;

ALTER TABLE users
ALTER COLUMN enabled
SET DEFAULT true;