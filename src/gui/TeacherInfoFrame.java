// ÖĞRETMEN PANELİ

package gui;

import database.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class TeacherInfoFrame extends JFrame {
    public TeacherInfoFrame(Teacher loggedInTeacher) {
        setTitle("Profil Bilgileri");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Tablo modeli oluştur
        String[] columnNames = {"ID", "Ad", "Soyad", "Şifre", "Cinsiyet", "Bölüm", "Branşlarım", "Atanan Dersler"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        // Verileri tabloya ekle

            List<Course> courseList = loggedInTeacher.getCourses();
            String courses = courseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Ders Yok");
            List<Course> assignedCourseList = loggedInTeacher.getAssignedCourses();
            String assignedCourses = assignedCourseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Ders Yok");
            
           
            
            model.addRow(new Object[]{
            		loggedInTeacher.getId(),
            		loggedInTeacher.getName(),
            		loggedInTeacher.getSurname(),
            		loggedInTeacher.getPassword(),
            		loggedInTeacher.getGender(),
            		loggedInTeacher.getDepartment(),
                    courses,
                    assignedCourses
            });

        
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
