// ADMİN PANELİ

package gui;

import database.Admin;
import database.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class DisplayAllStudents extends JFrame {
    public DisplayAllStudents() {
        setTitle("Tüm Öğrenciler");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        Admin admin = Database.admins.get("admin1"); // Örneğin "admin1" id'si ile

        // Tablo modelini al ve tabloyu oluştur
        DefaultTableModel model = admin.displayAllStudentsTableModel();
        
        // Tabloyu oluştur ve panele ekle
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Kapatma butonu
        JButton closeButton = new JButton("Kapat");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);
    }
}
