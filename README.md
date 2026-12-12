# NT Hospital Management (Java + MySQL)

A small hospital management app. It stores patients, doctors, doctor availability and appointments in MySQL, and comes with two front ends:

- **Console menu** (`HospitalManagement`): add and view patients, view doctors, set a doctor's available dates, book appointments.
- **Window app** (`MainUI`, Java Swing): the same actions with buttons and forms.

An appointment can only be booked when the patient and doctor exist, the doctor is marked available on that date, and the doctor has fewer than 5 appointments that day.

## Requirements

- Java (JDK 17 or newer)
- Docker Desktop (runs MySQL for you)

The MySQL JDBC driver is included in `lib/`.

## Setup (first time)

1. Create a file called `.env` in the project folder:

   ```
   DB_URL=jdbc:mysql://localhost:3306/hospitalmanagement
   DB_USER=root
   DB_PASSWORD='choose-a-password'
   ```

   Keep the single quotes around the password. `.env` is ignored by git, so the password never gets committed.

2. Start MySQL:

   ```
   docker compose up -d
   ```

   The first start creates the database and tables from `db/schema.sql`, with three sample doctors.

## Run

From the project folder (PowerShell):

```powershell
javac -d out -cp lib\mysql-connector-j-9.4.0.jar src\*.java

# window app
java -cp "out;lib\mysql-connector-j-9.4.0.jar" MainUI

# or the console menu
java -cp "out;lib\mysql-connector-j-9.4.0.jar" HospitalManagement
```

On macOS or Linux use `:` instead of `;` in the `-cp` value.

Stop MySQL when you're done with `docker compose stop`. To wipe all data and start fresh, use `docker compose down -v`.

## Project layout

| Path | What it is |
|------|------------|
| `src/DatabaseUtil.java` | Opens the database connection using settings from `.env` or environment variables |
| `src/HospitalManagement.java` | Console menu and appointment booking rules |
| `src/Patients.java`, `src/Doctors.java` | Database queries for patients and doctors |
| `src/MainUI.java` | Main window of the Swing app |
| `src/*Form.java`, `src/*Window.java` | Swing forms and tables opened from the main window |
| `db/schema.sql` | Tables and sample doctors |
| `docker-compose.yml` | MySQL 8.4 in Docker |
