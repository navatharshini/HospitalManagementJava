-- Tables for the hospital management app (database: hospitalmanagement)
CREATE DATABASE IF NOT EXISTS hospitalmanagement;
USE hospitalmanagement;

CREATE TABLE IF NOT EXISTS patients (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  gender VARCHAR(10),
  age INT
);

CREATE TABLE IF NOT EXISTS doctors (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  dept VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS doctor_availability (
  id INT AUTO_INCREMENT PRIMARY KEY,
  doctor_id INT NOT NULL,
  available_date DATE NOT NULL,
  FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

CREATE TABLE IF NOT EXISTS appointments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  appointment_date DATE NOT NULL,
  FOREIGN KEY (patient_id) REFERENCES patients(id),
  FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

-- The app has no "add doctor" option, so start with a few doctors.
INSERT INTO doctors (name, dept)
SELECT * FROM (SELECT 'Dr. Kumar', 'Cardiology' UNION ALL
               SELECT 'Dr. Priya', 'Neurology' UNION ALL
               SELECT 'Dr. Arjun', 'Orthopedics') AS seed
WHERE NOT EXISTS (SELECT 1 FROM doctors);
