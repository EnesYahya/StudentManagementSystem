// ADMİN PANELİ

package gui;

import database.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class DisplayAllCourses extends JFrame {
    public DisplayAllCourses() {
        setTitle("Tüm Dersler");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        Admin admin = Database.admins.get("admin1");

        DefaultTableModel model = admin.displayAllCoursesTableModel();

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Kapatma butonu
        JButton closeButton = new JButton("Kapat");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);
    }
}
