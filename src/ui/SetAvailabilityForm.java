package ui;

import javax.swing.*;
import java.sql.*;

public class SetAvailabilityForm extends JFrame {
    public SetAvailabilityForm(Connection connection) {
        setTitle("Set Doctor Availability");
        setSize(350, 200);
        setLayout(null);

        JLabel doctorIdLabel = new JLabel("Doctor ID:");
        doctorIdLabel.setBounds(20, 20, 100, 25);
        add(doctorIdLabel);

        JTextField doctorIdField = new JTextField();
        doctorIdField.setBounds(130, 20, 150, 25);
        add(doctorIdField);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(20, 60, 150, 25);
        add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(170, 60, 110, 25);
        add(dateField);

        JButton submitBtn = new JButton("Set Availability");
        submitBtn.setBounds(100, 110, 150, 30);
        add(submitBtn);

        submitBtn.addActionListener(e -> {
            int doctorId = Integer.parseInt(doctorIdField.getText());
            String date = dateField.getText();

            try {
                String checkQuery = "SELECT * FROM doctor_availability WHERE doctor_id = ? AND available_date = ?";
                PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
                checkStmt.setInt(1, doctorId);
                checkStmt.setString(2, date);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Already marked as available.");
                } else {
                    String insertQuery = "INSERT INTO doctor_availability (doctor_id, available_date) VALUES (?, ?)";
                    PreparedStatement insertStmt = connection.prepareStatement(insertQuery);
                    insertStmt.setInt(1, doctorId);
                    insertStmt.setString(2, date);
                    int rows = insertStmt.executeUpdate();

                    if (rows > 0)
                        JOptionPane.showMessageDialog(this, "Availability set.");
                    else
                        JOptionPane.showMessageDialog(this, "Failed to set availability.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
