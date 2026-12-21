SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE cancellation_fees;
TRUNCATE TABLE appointments;
TRUNCATE TABLE patients;
TRUNCATE TABLE doctors;
TRUNCATE TABLE departments;
SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================================
-- Seed Data for Multi-Doctor Appointment, Prescription & Billing Backend
-- Database: MySQL 8.x (clinic_flow_db)
-- Order respects foreign key constraints:
--   departments -> doctors -> patients -> appointments -> cancellation_fees
-- ============================================================================

-- 1. DEPARTMENTS
INSERT INTO departments (name, floor_name, is_active, created_at, updated_at) VALUES
('Cardiology', '2nd Floor', TRUE, NOW(), NOW()),
('Orthopedics', '3rd Floor', TRUE, NOW(), NOW()),
('Pediatrics', '1st Floor', TRUE, NOW(), NOW()),
('Neurology', '4th Floor', TRUE, NOW(), NOW()),
('Dermatology', '1st Floor', TRUE, NOW(), NOW()),
('ENT', '2nd Floor', FALSE, NOW(), NOW());

-- 2. DOCTORS
-- Note: department_id references departments(id) inserted above (1..6)
INSERT INTO doctors (full_name, specialization, consultation_fee, is_available, department_id, created_at, updated_at) VALUES
('Dr. Amit Patel', 'Interventional Cardiology', 800.00, TRUE, 1, NOW(), NOW()),
('Dr. Neha Sharma', 'Non-Invasive Cardiology', 700.00, TRUE, 1, NOW(), NOW()),
('Dr. Rajesh Mehta', 'Joint Replacement & Spine', 900.00, TRUE, 2, NOW(), NOW()),
('Dr. Priya Deshmukh', 'Sports Injury Specialist', 750.00, TRUE, 2, NOW(), NOW()),
('Dr. Kavita Joshi', 'Pediatric Care & Immunization', 500.00, TRUE, 3, NOW(), NOW()),
('Dr. Vikram Nair', 'Neurologist', 1000.00, TRUE, 4, NOW(), NOW()),
('Dr. Sneha Kulkarni', 'Clinical Dermatology', 600.00, TRUE, 5, NOW(), NOW()),
('Dr. Arjun Rao', 'ENT Surgeon', 650.00, FALSE, 6, NOW(), NOW());

-- 3. PATIENTS
INSERT INTO patients (full_name, phone_no, email, registration_date, is_active, created_at, updated_at) VALUES
('Rahul Mehta', '9876543210', 'rahul.mehta@example.com', '2026-12-01', TRUE, NOW(), NOW()),
('Ananya Verma', '9823456789', 'ananya.verma@example.com', '2026-12-05', TRUE, NOW(), NOW()),
('Suresh Patel', '9898123456', 'suresh.patel@example.com', '2026-12-10', TRUE, NOW(), NOW()),
('Meera Iyer', '9765432109', 'meera.iyer@example.com', '2026-12-12', TRUE, NOW(), NOW()),
('Karan Malhotra', '9811223344', 'karan.malhotra@example.com', '2026-12-15', TRUE, NOW(), NOW()),
('Pooja Desai', '9900112233', 'pooja.desai@example.com', '2026-12-18', FALSE, NOW(), NOW());

-- 4. APPOINTMENTS
-- Respects UNIQUE (doctor_id, appointment_date, time_slot)
-- appointment_status values: BOOKED, COMPLETED, CANCELLED, NO_SHOW
INSERT INTO appointments (appointment_date, time_slot, appointment_status, doctor_id, patient_id, created_at, updated_at) VALUES
('2026-12-22', '10:00:00', 'BOOKED', 1, 1, NOW(), NOW()),
('2026-12-22', '10:30:00', 'BOOKED', 1, 2, NOW(), NOW()),
('2026-12-23', '11:00:00', 'BOOKED', 3, 3, NOW(), NOW()),
('2026-12-20', '09:30:00', 'COMPLETED', 2, 1, NOW(), NOW()),
('2026-12-19', '14:00:00', 'COMPLETED', 5, 4, NOW(), NOW()),
('2026-12-21', '16:00:00', 'CANCELLED', 1, 3, NOW(), NOW()),
('2026-12-21', '11:30:00', 'CANCELLED', 4, 2, NOW(), NOW()),
('2026-12-22', '15:00:00', 'CANCELLED', 6, 5, NOW(), NOW()),
('2026-12-18', '10:00:00', 'NO_SHOW', 7, 4, NOW(), NOW()),
('2026-12-24', '12:00:00', 'BOOKED', 7, 5, NOW(), NOW());

-- 5. CANCELLATION FEES
-- Linked 1:1 to CANCELLED appointments (id: 6, 7, 8)
-- paid_status values: UNPAID, PAID, WAIVED
INSERT INTO cancellation_fees (amount, reason, paid_status, appointment_id, created_at, updated_at) VALUES
(200.00, 'Late cancellation (less than 24 hours notice): Personal emergency', 'UNPAID', 6, NOW(), NOW()),
(200.00, 'Late cancellation (less than 24 hours notice): Travel delay', 'PAID', 7, NOW(), NOW()),
(200.00, 'Late cancellation (less than 24 hours notice): Rescheduled | Waived: First-time exception', 'WAIVED', 8, NOW(), NOW());