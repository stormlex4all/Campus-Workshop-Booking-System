-- 1) add the column as nullable,
-- 2) populate every existing row,
-- 3) make it required.

ALTER TABLE workshop ADD COLUMN start_time DATETIME NULL;

-- Two Phase 1 workshops are scheduled in the past (used to test "Registration closed").
UPDATE workshop SET start_time = '2026-09-15 10:00:00' WHERE title = 'Java Fundamentals for Beginners';
UPDATE workshop SET start_time = '2026-10-20 13:00:00' WHERE title = 'Building REST APIs with Java';

-- The remaining Phase 1 workshops stay upcoming well beyond the marking period.
UPDATE workshop SET start_time = '2027-05-12 10:00:00' WHERE title = 'SQL Queries Made Simple';
UPDATE workshop SET start_time = '2027-05-05 13:00:00' WHERE title = 'Resume and Cover Letter Clinic';
UPDATE workshop SET start_time = '2027-06-09 14:00:00' WHERE title = 'Mock Interview Practice';
UPDATE workshop SET start_time = '2027-05-19 12:00:00' WHERE title = 'LinkedIn Profile Makeover';
UPDATE workshop SET start_time = '2027-07-07 10:00:00' WHERE title = 'Spreadsheet Skills for Students';
UPDATE workshop SET start_time = '2027-04-28 15:00:00' WHERE title = 'Version Control with Git';
UPDATE workshop SET start_time = '2027-08-04 11:00:00' WHERE title = 'Time Management for Students';
UPDATE workshop SET start_time = '2027-07-21 13:00:00' WHERE title = 'Study Strategies for Exam Season';

-- we added a Safety net just in case there were any extra rows created through the Phase 1 API on a development database.
UPDATE workshop SET start_time = '2027-09-01 10:00:00' WHERE start_time IS NULL;

ALTER TABLE workshop MODIFY start_time DATETIME NOT NULL;
