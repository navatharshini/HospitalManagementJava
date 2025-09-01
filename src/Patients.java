import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Patients {
 private Connection connection;
 private Scanner scn;

 public Patients(Connection connection,Scanner scn) {
     this.connection = connection;
     this.scn = scn;
 }


    public void addPatient() {
        try {
            String name = "";
            while (name.isEmpty()) {
                System.out.println("Enter the patient Name: ");
                name = scn.nextLine().trim();
            }

            int age = HospitalManagement.readInt(scn, "Enter the patient Age: ");

            System.out.println("Enter the patient Gender: ");
            String gender = scn.nextLine().trim();

            String query = "insert into patients (name, gender, age) values (?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setInt(3, age);

            int affectedrows = ps.executeUpdate();
            if (affectedrows > 0) {
                System.out.println("Patient Added Successfully");
            } else {
                System.out.println("Patient Add Failed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



 public  void viewpatient(){
     String query="select * from patients";
     try{
         PreparedStatement ps=connection.prepareStatement(query);
         ResultSet rs=ps.executeQuery();
         System.out.println("Patient ");
         while(rs.next()){
             int id=rs.getInt("id");
             String name=rs.getString("name");
             String gender=rs.getString("gender");
             int age=rs.getInt("age");
             System.out.printf("|%-12s|%-8s|%-8s|%-10s|\n",id ,name,age,gender);




         }

     }catch (Exception e){
         e.printStackTrace();
     }


 }


 public boolean getpatientId(int id){
     String query="select * from patients where id=?";
     try{
         PreparedStatement ps= connection.prepareStatement(query);
         ps.setInt(1,id);
         ResultSet r=ps.executeQuery();

         if(r.next()) return true;
         else return false;

     } catch (Exception e) {
         e.printStackTrace();
     }
     return false;
 }

}












