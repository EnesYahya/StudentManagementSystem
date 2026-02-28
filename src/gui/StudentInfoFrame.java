// ÖĞRENCİ PANELİ

package gui;

import database.Database;
import database.Department;
import database.Student;
import database.Teacher;
import database.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class StudentInfoFrame extends JFrame {
    public StudentInfoFrame(Student loggedInStudent) {
        setTitle(" Profil Bilgileri");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Tablo modeli oluştur
        String[] columnNames = {"ID", "Ad", "Soyad", "Şifre", "Cinsiyet", "Öğrenci Numarası ", "Bölümler", "Dersler"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        // Verileri tabloya ekle

            List<Course> courseList = loggedInStudent.getEnrolledCourses();
            String courses = courseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Ders Yok");
            
            List<Department> departmentList = loggedInStudent.getDepartments();
            String departments = departmentList.stream()
                                       .map(Department::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Bölüm Yok");
            
            
            model.addRow(new Object[]{
            		loggedInStudent.getId(),
                    loggedInStudent.getName(),
                    loggedInStudent.getSurname(),
                    loggedInStudent.getPassword(),
                    loggedInStudent.getGender(),
                    loggedInStudent.getSchoolNumber(),
                    departments,
                    courses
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
