package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;

public class MainUI {
    public static void main(String[] args) {
        Connection connection = DatabaseUtil.getConnection();
        if (connection == null) {
            JOptionPane.showMessageDialog(null, "Failed to connect to DB.");
            return;
        }

        Patients patients = new Patients(connection, new java.util.Scanner(System.in));
        Doctors doctors = new Doctors(connection);

        JFrame frame = new JFrame("🏥 NT Hospital Management");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(6, 1, 10, 10));

        JButton addPatientBtn = new JButton("Add Patient");
        JButton viewPatientsBtn = new JButton("View Patients");
        JButton viewDoctorsBtn = new JButton("View Doctors");
        JButton setAvailabilityBtn = new JButton("Set Doctor Availability");
        JButton bookAppointmentBtn = new JButton("Book Appointment");

        frame.add(addPatientBtn);
        frame.add(viewPatientsBtn);
        frame.add(viewDoctorsBtn);
        frame.add(setAvailabilityBtn);
        frame.add(bookAppointmentBtn);

        addPatientBtn.addActionListener(e -> new AddPatientForm(connection));
        viewPatientsBtn.addActionListener(e -> new ViewPatientsWindow(connection));
        viewDoctorsBtn.addActionListener(e -> new ViewDoctorsWindow(connection));
        setAvailabilityBtn.addActionListener(e -> new SetAvailabilityForm(connection));
        bookAppointmentBtn.addActionListener(e -> new BookAppointmentForm(connection));

        frame.setVisible(true);
    }
}
