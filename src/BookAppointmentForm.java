import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookAppointmentForm extends JFrame {
    public BookAppointmentForm(Connection connection) {
        setTitle("Book Appointment");
        setSize(350, 250);
        setLayout(null);

        Patients patients = new Patients(connection, null);
        Doctors doctors = new Doctors(connection);

        JLabel patientLabel = new JLabel("Patient ID:");
        patientLabel.setBounds(20, 20, 130, 25);
        add(patientLabel);

        JTextField patientField = new JTextField();
        patientField.setBounds(170, 20, 130, 25);
        add(patientField);

        JLabel doctorLabel = new JLabel("Doctor ID:");
        doctorLabel.setBounds(20, 60, 130, 25);
        add(doctorLabel);

        JTextField doctorField = new JTextField();
        doctorField.setBounds(170, 60, 130, 25);
        add(doctorField);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(20, 100, 150, 25);
        add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(170, 100, 130, 25);
        add(dateField);

        JButton submitBtn = new JButton("Book");
        submitBtn.setBounds(110, 150, 120, 30);
        add(submitBtn);

        submitBtn.addActionListener(e -> {
            int patientId;
            int doctorId;
            try {
                patientId = Integer.parseInt(patientField.getText().trim());
                doctorId = Integer.parseInt(doctorField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Patient ID and Doctor ID must be numbers.");
                return;
            }
            String date = dateField.getText().trim();

            if (!patients.getpatientId(patientId) || !doctors.getdoctorid(doctorId)) {
                JOptionPane.showMessageDialog(this, "Invalid Patient ID or Doctor ID.");
                return;
            }
            if (!HospitalManagement.checkdoctoravailability(doctorId, date, connection)) {
                JOptionPane.showMessageDialog(this, "Doctor is not available on that date or is fully booked.");
                return;
            }

            try {
                String query = "INSERT INTO appointments (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";
                PreparedStatement ps = connection.prepareStatement(query);
                ps.setInt(1, patientId);
                ps.setInt(2, doctorId);
                ps.setString(3, date);
                if (ps.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(this, "Appointment booked successfully.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to book appointment.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
