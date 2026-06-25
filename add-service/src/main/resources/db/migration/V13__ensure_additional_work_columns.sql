ALTER TABLE additional_work ADD COLUMN IF NOT EXISTS semester      SMALLINT;
ALTER TABLE additional_work ADD COLUMN IF NOT EXISTS academic_year VARCHAR(9);
ALTER TABLE additional_work ADD COLUMN IF NOT EXISTS total_hours   INTEGER;
ALTER TABLE additional_work ADD COLUMN IF NOT EXISTS ects_credits  INTEGER;
ALTER TABLE additional_work ADD COLUMN IF NOT EXISTS state         VARCHAR(20);
