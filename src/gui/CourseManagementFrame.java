// ADMİN PANELİ

package gui;

import database.Database;
import database.Department;
import database.Course;

import javax.swing.*;
import java.awt.*;
import java.util.stream.Stream;

public class CourseManagementFrame extends JFrame {
    public CourseManagementFrame() {
        setTitle("Ders Ekle/Sil");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Arka plan rengi
        getContentPane().setBackground(Color.decode("#E6F0FF"));

        // GridBagLayout kullanımı
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Ders ID
        JLabel courseIdLabel = new JLabel("Ders ID:");
        add(courseIdLabel, gbc);

        gbc.gridx = 1;
        JTextField courseIdField = new JTextField(15);
        add(courseIdField, gbc);

        // Ders Adı
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel courseNameLabel = new JLabel("Ders Adı:");
        add(courseNameLabel, gbc);

        gbc.gridx = 1;
        JTextField courseNameField = new JTextField(15);
        add(courseNameField, gbc);

        // Bölüm Seçimi
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel departmentLabel = new JLabel("Bölüm Seç:");
        add(departmentLabel, gbc);

        gbc.gridx = 1;
        JComboBox<Department> departmentDropdown = new JComboBox<>();
        for (Department department : Database.departments.values()) {
            departmentDropdown.addItem(department);
        }
        add(departmentDropdown, gbc);

        // Ekle Butonu
        gbc.gridx = 0;
        gbc.gridy++;
        JButton addButton = new JButton("Ekle");
        addButton.setBackground(Color.decode("#28A745"));
        addButton.setForeground(Color.WHITE);
        add(addButton, gbc);

        // Sil Butonu
        gbc.gridx = 1;
        JButton deleteButton = new JButton("Sil");
        deleteButton.setBackground(Color.decode("#DC3545"));
        deleteButton.setForeground(Color.WHITE);
        add(deleteButton, gbc);

        // Sonuç Alanı
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JTextArea resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane, gbc);

        // Ders Ekleme
        addButton.addActionListener(e -> {
            String courseId = courseIdField.getText().trim();
            String courseName = courseNameField.getText().trim();
            Department selectedDepartment = (Department) departmentDropdown.getSelectedItem();

            if (courseId.isEmpty() || courseName.isEmpty() || selectedDepartment == null) {
                resultArea.setText("Hata: Tüm alanlar doldurulmalıdır.");
                return;
            }

            if (Database.courses.containsKey(courseId)) {
                resultArea.setText("Hata: Bu ID'ye sahip bir ders zaten mevcut.");
                return;
            }

            Course course = new Course(courseId, courseName, selectedDepartment);
            selectedDepartment.addCourse(course);
            Database.courses.put(courseId, course);
            resultArea.setText("Başarıyla eklendi: " + courseName);
        });

        // Ders Silme
        deleteButton.addActionListener(e -> {
            String courseId = courseIdField.getText().trim();

            if (courseId.isEmpty()) {
                resultArea.setText("Hata: Ders ID'si girilmelidir.");
                return;
            }

            if (!Database.courses.containsKey(courseId)) {
                resultArea.setText("Hata: Bu ID'ye sahip bir ders bulunamadı.");
                return;
            }

            Database.courses.remove(courseId);
            resultArea.setText("Başarıyla silindi: ID = " + courseId);
        });
    }
}
