INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
('natraj', 'MALE', '2025-01-29', 'natraj.ms799@gmail.com', 'O_POSITIVE'),
('Rohit', 'FEMALE', '2023-06-19', 'rohit.bi799@gmail.com', 'A_POSITIVE'),
('Zoya', 'MALE', '2015-09-20', 'zoya.ms799@gmail.com', 'B_POSITIVE'),
('Rohan', 'FEMALE', '2023-09-28', 'rohan.ms799@gmail.com', 'AB_POSITIVE'),
('Aadil', 'MALE', '2013-09-13', 'aadil.bbit799@gmail.com', 'O_POSITIVE');


INSERT INTO doctor (name, specialization, email)
VALUES
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
    ('Dr. Aejun Nair', 'Orthopedics', 'arjun.nair@example.com');


INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
    ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
    ('2025-07-02 11:00:00', 'Skin Rash', 2, 2),
    ('2025-07-03 09:45:00', 'Knee Pain', 3, 3),
    ('2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
    ('2025-07-05 16:15:00', 'Consultation', 1, 4),
    ('2025-07-06 08:30:00', 'Allergy Treatment', 1, 5);
