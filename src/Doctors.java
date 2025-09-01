import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Doctors {
    private Connection connection;
    public Doctors(Connection connection) {
        this.connection=connection;
    }



    public void viewDoctors(){
        String query ="select * from doctors";
        try{
            PreparedStatement ps=connection.prepareStatement(query);
            ResultSet r=ps.executeQuery();
            System.out.println("Doctor details: ");
            System.out.println("|doctor_ id |        Name       |      dept      |");
            while (r.next()){
                int id=r.getInt("id");
                String name=r.getString("name");
                String dept=r.getString("dept");
                System.out.printf("|%-10s|%-20s|%-14s|\n", id,name,dept);

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public boolean getdoctorid(int id){
        String query="select * from doctors where id=?";
        try {


            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet r = ps.executeQuery();
            if (r.next()) {
                return true;
            } else {
                return false;

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;


    }

    public void setAvailableSlots(int doctorId, String date,Connection connection) {
        try {

            // 1. Check if doctor is already available on that date
            String checkQuery = "SELECT * FROM doctor_availability WHERE doctor_id = ? AND available_date = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
            checkStmt.setInt(1, doctorId);
            checkStmt.setString(2, date);

            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                System.out.println("Doctor is already marked available on this date.");
            } else {
                // 2. Insert new availability
                String insertQuery = "INSERT INTO doctor_availability (doctor_id, available_date) VALUES (?, ?)";
                PreparedStatement insertStmt = connection.prepareStatement(insertQuery);
                insertStmt.setInt(1, doctorId);
                insertStmt.setString(2, date);

                int rowsInserted = insertStmt.executeUpdate();
                if (rowsInserted > 0) {
                    System.out.println("Availability added successfully.");
                } else {
                    System.out.println("Failed to add availability.");
                }
            }


        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }




}
