// ADMİN PANELİ

package gui;

import database.Database;
import database.Teacher;
import database.Admin;
import database.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class DisplayAllTeachers extends JFrame {
    public DisplayAllTeachers() {
        setTitle(" Tüm Öğretmenler");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        Admin admin = Database.admins.get("admin1");

        DefaultTableModel model = admin.displayAllTeachersTableModel();
        
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Kapatma butonu
        JButton closeButton = new JButton("Kapat");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);
    }
}
