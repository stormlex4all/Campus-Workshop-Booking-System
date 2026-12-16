-- A booking connects one student to one workshop.
-- A student can hold at most one booking per workshop (uk_booking_student_workshop).

CREATE TABLE booking (
     id          BIGINT   AUTO_INCREMENT PRIMARY KEY,
     student_id  BIGINT   NOT NULL,
     workshop_id BIGINT   NOT NULL,
     booked_at   DATETIME NOT NULL,
     CONSTRAINT fk_booking_student  FOREIGN KEY (student_id)  REFERENCES app_user (id),
     CONSTRAINT fk_booking_workshop FOREIGN KEY (workshop_id) REFERENCES workshop (id),
     CONSTRAINT uk_booking_student_workshop UNIQUE (student_id, workshop_id)
);
