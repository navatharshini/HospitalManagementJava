package ui;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewDoctorsWindow extends JFrame {
    public ViewDoctorsWindow(Connection connection) {
        setTitle("Doctor List");
        setSize(500, 300);
        String[] columns = {"ID", "Name", "Department"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try {
            String query = "SELECT * FROM doctors";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("dept")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(table));
        setVisible(true);
    }
}
