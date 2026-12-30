ALTER TABLE students
    ADD COLUMN created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP;

CREATE INDEX idx_students_created_at
    ON students (created_at DESC);
