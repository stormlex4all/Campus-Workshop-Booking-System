--   Demo data. All info is fictional; classroom demo logins are listed in README.md.
--   admin@campus.test / Admin@2221 (ADMIN)
--   alex.student@campus.test / Student@2221 (STUDENT)
--   bella.student@campus.test / Student@2221 (STUDENT)
--   chris.student@campus.test / Student@2221 (STUDENT, no bookings - to be used for "full" and "started" refusals)

INSERT INTO app_user (full_name, email, password_hash, role) VALUES
     ('Workshop Administrator', 'admin@campus.test', '$2a$10$ky.n//seSdipib7ElgE2leTtnWpbpiJY2orRK8tP83oii6.wfyu7W', 'ADMIN'),
     ('Alex Morgan', 'alex.student@campus.test',  '$2a$10$RfH30hJkpwV0dkZdj6M1Qe.nCu7JcQpOnLRDjkO.snRot9hAiwXDW', 'STUDENT'),
     ('Bella Chen', 'bella.student@campus.test', '$2a$10$RfH30hJkpwV0dkZdj6M1Qe.nCu7JcQpOnLRDjkO.snRot9hAiwXDW', 'STUDENT'),
     ('Chris Okoro', 'chris.student@campus.test', '$2a$10$RfH30hJkpwV0dkZdj6M1Qe.nCu7JcQpOnLRDjkO.snRot9hAiwXDW', 'STUDENT');

-- A two-seat upcoming workshop. Booked by Alex and Bella below, so it is FULL and has two bookings
-- (used to test the full refusal and the "capacity cannot go below booking count" rule).
INSERT INTO workshop (title, category, presenter, duration_minutes, capacity, start_time) VALUES
    ('Capstone Pitch Practice', 'Career', 'Priya Raman', 60, 2, '2027-06-02 14:00:00');

-- Past workshop with an existing booking and free seats (Java Fundamentals, capacity 24, Alex booked).
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-09-01 09:15:00'
FROM app_user u, workshop w
WHERE u.email = 'alex.student@campus.test' AND w.title = 'Java Fundamentals for Beginners';

-- Past workshop booked by Bella (used in the administrator "Remove" test, E2).
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-10-05 16:40:00'
FROM app_user u, workshop w
WHERE u.email = 'bella.student@campus.test' AND w.title = 'Building REST APIs with Java';

-- Upcoming booking that Alex can cancel (C8) and try to book again (C7 duplicate),
-- and that Bella must not be able to cancel (C15).
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-11-20 11:05:00'
FROM app_user u, workshop w
WHERE u.email = 'alex.student@campus.test' AND w.title = 'Resume and Cover Letter Clinic';

-- Both seats of Capstone Pitch Practice (Bella booked after Alex, for registration ordering).
INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-11-25 10:00:00'
FROM app_user u, workshop w
WHERE u.email = 'alex.student@campus.test' AND w.title = 'Capstone Pitch Practice';

INSERT INTO booking (student_id, workshop_id, booked_at)
SELECT u.id, w.id, '2026-11-26 14:30:00'
FROM app_user u, workshop w
WHERE u.email = 'bella.student@campus.test' AND w.title = 'Capstone Pitch Practice';
