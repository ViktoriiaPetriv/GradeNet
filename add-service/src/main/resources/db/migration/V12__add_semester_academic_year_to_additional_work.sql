ALTER TABLE additional_work
    ADD COLUMN semester      SMALLINT,
    ADD COLUMN academic_year VARCHAR(9),
    ADD COLUMN total_hours   INTEGER,
    ADD COLUMN ects_credits  INTEGER,
    ADD COLUMN state         VARCHAR(20);
