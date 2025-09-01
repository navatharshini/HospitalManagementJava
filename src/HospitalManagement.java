import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class HospitalManagement {
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        try{
            Connection connection= DatabaseUtil.getConnection();
            if (connection == null) {
                System.out.println("Could not connect to the database. Check DB_PASSWORD, DB_URL and DB_USER in your .env file.");
                return;
            }
            System.out.println("DB connected");
            Patients patient=new Patients(connection,scn);
            Doctors doctor=new Doctors(connection);    ///////////////////////////////
            while(true){
                System.out.println("Welcome to NT Hospital" );
                System.out.println("1. Add Patient");
                System.out.println("2. View Patient Details");
                System.out.println("3. View Doctor Details");
                System.out.println("4. Set available slots for doctor"); ////  we alredy have doctors in doctors table
               ///////////////////////////////////////////////////////////// add to  doctor_availability
                System.out.println("5. Book an Appointment");
                System.out.println("6. Exit");
                System.out.println("Enter your choice");

                // Read whole lines so no leftover newline is picked up by the next prompt.
                if (!scn.hasNextLine()) break;
                int choice = parseIntOrMinusOne(scn.nextLine());
                switch (choice){
                    case 1:patient.addPatient();break;
                    case 2:patient.viewpatient();break;
                    case 3:doctor.viewDoctors();break;


                    case 4:
                        int doctorId = readInt(scn, "Enter Doctor ID: ");

                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        String date = scn.nextLine().trim();

                        doctor.setAvailableSlots(doctorId, date,connection);
                        break;

                    case 5:
                        bookappointment(connection, scn, patient, doctor);
                        break;

                    case 6:
                        System.out.println("Thank you for using NT Hospital. Goodbye!");
                        connection.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Please enter a number from 1 to 6.");
                }
            }

        }catch(Exception e){
           e.printStackTrace();
        }

    }

    private static int parseIntOrMinusOne(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Keeps asking until the user types a whole number.
    static int readInt(Scanner scn, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scn.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public static void bookappointment(Connection connection, Scanner scn, Patients patient, Doctors doctor) {
        int patientID = readInt(scn, "Enter Patient ID: ");

        System.out.print("Enter Patient Name: ");
        String patientName = scn.nextLine().trim();  // Optional – not used for checking ID

        int doctorID = readInt(scn, "Enter the Doctor ID: ");

        System.out.print("Enter the appointment Date (YYYY-MM-DD): ");
        String appointmentDate = scn.nextLine().trim();

        if (patient.getpatientId(patientID) && doctor.getdoctorid(doctorID)) {
            if (checkdoctoravailability(doctorID, appointmentDate, connection)) {
                try {
                    String insertQuery = "INSERT INTO appointments (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";
                    PreparedStatement stmt = connection.prepareStatement(insertQuery);
                    stmt.setInt(1, patientID);
                    stmt.setInt(2, doctorID);
                    stmt.setString(3, appointmentDate);

                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        System.out.println("Appointment booked successfully.");
                    } else {
                        System.out.println("Failed to book appointment.");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Doctor is not available or has reached maximum appointments.");
            }
        } else {
            System.out.println("Invalid Patient ID or Doctor ID.");
        }
    }

    public static boolean checkdoctoravailability(int doctorID, String appointmentDate, Connection connection) {
        try {
            // First, check if doctor is available on that date
            String availabilityQuery = "SELECT * FROM doctor_availability WHERE doctor_id = ? AND available_date = ?";
            PreparedStatement availabilityStmt = connection.prepareStatement(availabilityQuery);
            availabilityStmt.setInt(1, doctorID);
            availabilityStmt.setString(2, appointmentDate);
            ResultSet availRs = availabilityStmt.executeQuery();

            if (!availRs.next()) {
                // Doctor is not available on that date
                System.out.println("Doctor is not available on " + appointmentDate);
                return false;
            }

            // Second, check how many appointments already exist
            String appointmentCountQuery = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";
            PreparedStatement countStmt = connection.prepareStatement(appointmentCountQuery);
            countStmt.setInt(1, doctorID);
            countStmt.setString(2, appointmentDate);
            ResultSet countRs = countStmt.executeQuery();

            if (countRs.next()) {
                int count = countRs.getInt(1);
                return count < 5; // Only allow if less than 5 appointments1
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


}
