-- Tornar a coluna password opcional (aceita NULL)
ALTER TABLE users ALTER COLUMN password DROP NOT NULL;
