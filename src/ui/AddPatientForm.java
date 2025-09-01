package ui;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddPatientForm extends JFrame {
    public AddPatientForm(Connection connection) {
        setTitle("Add Patient");
        setSize(300, 300);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(100, 20, 150, 25);
        add(nameField);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(20, 60, 80, 25);
        add(ageLabel);

        JTextField ageField = new JTextField();
        ageField.setBounds(100, 60, 150, 25);
        add(ageField);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(20, 100, 80, 25);
        add(genderLabel);

        JTextField genderField = new JTextField();
        genderField.setBounds(100, 100, 150, 25);
        add(genderField);

        JButton submitBtn = new JButton("Add Patient");
        submitBtn.setBounds(80, 150, 120, 30);
        add(submitBtn);

        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderField.getText();

            try {
                String query = "INSERT INTO patients (name, gender, age) VALUES (?, ?, ?)";
                PreparedStatement ps = connection.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, gender);
                ps.setInt(3, age);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Patient Added Successfully");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to Add Patient");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
