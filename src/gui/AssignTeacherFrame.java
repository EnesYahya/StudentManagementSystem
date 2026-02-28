// ADMİN PANELİ

package gui;

import database.Database;
import database.Department;
import database.Course;
import database.Teacher;

import javax.swing.*;
import java.awt.*;

public class AssignTeacherFrame extends JFrame {
    public AssignTeacherFrame() {
        setTitle("Derse Öğretmen Ata");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Arka plan rengi
        getContentPane().setBackground(new Color(224, 247, 255));

        // Ana panel ve layout ayarları
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(224, 247, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Bölüm seçimi
        JLabel departmentLabel = new JLabel("Bölüm Seç:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        mainPanel.add(departmentLabel, gbc);

        JComboBox<String> departmentDropdown = new JComboBox<>();
        for (String departmentId : Database.departments.keySet()) {
            Department department = Database.departments.get(departmentId);
            departmentDropdown.addItem(department.getName());
        }
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(departmentDropdown, gbc);

        // Ders seçimi
        JLabel courseLabel = new JLabel("Ders Seç:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(courseLabel, gbc);

        JComboBox<String> courseDropdown = new JComboBox<>();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(courseDropdown, gbc);

        // Öğretmen seçimi
        JLabel teacherLabel = new JLabel("Öğretmen Seç:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(teacherLabel, gbc);

        JComboBox<String> teacherDropdown = new JComboBox<>();
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(teacherDropdown, gbc);

        // Butonlar
        JButton assignButton = new JButton("Ata");
        assignButton.setBackground(new Color(76, 175, 80));
        assignButton.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(assignButton, gbc);

        JButton removeButton = new JButton("Atanmış Öğretmeni Sil");
        removeButton.setBackground(new Color(244, 67, 54));
        removeButton.setForeground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 3;
        mainPanel.add(removeButton, gbc);

        // Sonuç mesajı
        JTextArea resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(scrollPane, gbc);

        add(mainPanel);

        // Bölüm seçildiğinde dersleri güncelle
        departmentDropdown.addActionListener(e -> {
            courseDropdown.removeAllItems();
            String selectedDepartment = (String) departmentDropdown.getSelectedItem();
            Database.departments.values().stream()
                .filter(dept -> dept.getName().equals(selectedDepartment))
                .findFirst()
                .ifPresent(department -> {
                    for (Course course : department.getCourses()) {
                        courseDropdown.addItem(course.getName());
                    }
                });
        });

        // Ders seçildiğinde öğretmenleri güncelle
        courseDropdown.addActionListener(e -> {
            teacherDropdown.removeAllItems();
            String selectedDepartment = (String) departmentDropdown.getSelectedItem();
            Database.departments.values().stream()
                .filter(dept -> dept.getName().equals(selectedDepartment))
                .findFirst()
                .ifPresent(department -> {
                    for (Teacher teacher : department.getTeachers()) {
                        teacherDropdown.addItem(teacher.getFullName());
                    }
                });
        });

        // Öğretmen atama işlemi
        assignButton.addActionListener(e -> {
            String selectedCourseName = (String) courseDropdown.getSelectedItem();
            String selectedTeacherName = (String) teacherDropdown.getSelectedItem();

            if (selectedCourseName == null || selectedTeacherName == null) {
                resultArea.setText("Lütfen bir ders ve öğretmen seçin.");
                return;
            }

            Course selectedCourse = Database.courses.values().stream()
                .filter(course -> course.getName().equals(selectedCourseName))
                .findFirst()
                .orElse(null);

            Teacher selectedTeacher = Database.teachers.values().stream()
                .filter(teacher -> teacher.getFullName().equals(selectedTeacherName))
                .findFirst()
                .orElse(null);

            if (selectedCourse != null && selectedTeacher != null && selectedCourse.getAssignedTeacher().getName() == null) {
                selectedCourse.setAssignedTeacher(selectedTeacher);
                selectedTeacher.addAssignedCourse(selectedCourse);
                resultArea.setText("Öğretmen atandı: " + selectedTeacher.getName() + " " +
                                   selectedTeacher.getSurname() + " -> " + selectedCourse.getName());
            } else {
                Teacher alreadyAssignedTeacher = selectedCourse.getAssignedTeacher();
                resultArea.setText("Atama Başarısız. Bu derse atanmış bir öğretmen zaten mevcut: " + 
                                   alreadyAssignedTeacher.getFullName());
            }
        });

        // Öğretmen kaldırma işlemi
        removeButton.addActionListener(e -> {
            String selectedCourseName = (String) courseDropdown.getSelectedItem();

            if (selectedCourseName == null) {
                resultArea.setText("Lütfen bir ders seçin.");
                return;
            }

            Course selectedCourse = Database.courses.values().stream()
                .filter(course -> course.getName().equals(selectedCourseName))
                .findFirst()
                .orElse(null);

            if (selectedCourse != null && selectedCourse.getAssignedTeacher().getName() != null) {
                Teacher assignedTeacher = selectedCourse.getAssignedTeacher();
                selectedCourse.setAssignedTeacher(new Teacher(null, null, null, null, null, null));
                assignedTeacher.removeAssignedCourse(selectedCourse);

                resultArea.setText("Öğretmen kaldırıldı: " + assignedTeacher.getFullName() +
                                   " -> " + selectedCourse.getName());
            } else {
                resultArea.setText("Silme başarısız: Ders bulunamadı ya da atanmış bir öğretmen yok.");
            }
        });
    }
}
