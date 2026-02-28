// ADMİN PANELİ

package gui;

import database.Course;
import database.Database;
import database.Department;
import database.Teacher;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class TeacherManagementFrame extends JFrame {
    private JComboBox<String> genderTypeCombo;

    public TeacherManagementFrame() {
        setTitle("Öğretmen Ekle/Sil");
        setSize(500, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Ana panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 248, 255)); // Hafif bir mavi tonu
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Öğeler
        JLabel idLabel = new JLabel("ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(idLabel, gbc);

        JTextField idField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 0;
        mainPanel.add(idField, gbc);

        JLabel nameLabel = new JLabel("İsim:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        mainPanel.add(nameField, gbc);

        JLabel surnameLabel = new JLabel("Soyisim:");
        surnameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(surnameLabel, gbc);

        JTextField surnameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        mainPanel.add(surnameField, gbc);

        JLabel passwordLabel = new JLabel("Şifre:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(passwordLabel, gbc);

        JTextField passwordField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 3;
        mainPanel.add(passwordField, gbc);

        JLabel departmentLabel = new JLabel("Bölüm Seç:");
        departmentLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 4;
        mainPanel.add(departmentLabel, gbc);

        JComboBox<String> departmentDropdown = new JComboBox<>();
        for (String departmentId : Database.departments.keySet()) {
            Department department = Database.departments.get(departmentId);
            departmentDropdown.addItem(department.getName());
        }
        gbc.gridx = 1;
        gbc.gridy = 4;
        mainPanel.add(departmentDropdown, gbc);

        JLabel courseLabel = new JLabel("Branş Seç:");
        courseLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 5;
        mainPanel.add(courseLabel, gbc);

        JComboBox<String> courseDropdown = new JComboBox<>();
        gbc.gridx = 1;
        gbc.gridy = 5;
        mainPanel.add(courseDropdown, gbc);

        JLabel genderLabel = new JLabel("Cinsiyet:");
        genderLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 6;
        mainPanel.add(genderLabel, gbc);

        genderTypeCombo = new JComboBox<>(new String[]{"Erkek", "Kadın"});
        gbc.gridx = 1;
        gbc.gridy = 6;
        mainPanel.add(genderTypeCombo, gbc);

        JButton addButton = new JButton("Ekle");
        addButton.setBackground(new Color(60, 179, 113)); // Yeşil
        addButton.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        mainPanel.add(addButton, gbc);

        JButton deleteButton = new JButton("Sil");
        deleteButton.setBackground(new Color(220, 20, 60)); // Kırmızı
        deleteButton.setForeground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 7;
        mainPanel.add(deleteButton, gbc);

        JTextArea resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        mainPanel.add(resultArea, gbc);

        // Bölüm seçildiğinde kursları güncelle
        departmentDropdown.addActionListener(e -> {
            courseDropdown.removeAllItems();
            String selectedDepartment = Objects.requireNonNull(departmentDropdown.getSelectedItem()).toString();
            Database.departments.values().stream()
                    .filter(dept -> dept.getName().equals(selectedDepartment))
                    .findFirst()
                    .ifPresent(department -> department.getCourses()
                            .forEach(course -> courseDropdown.addItem(course.getName())));
        });

        // Öğretmen ekleme
        addButton.addActionListener(e -> {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String surname = surnameField.getText().trim();
            String password = passwordField.getText().trim();
            String selectedDepartmentName = (String) departmentDropdown.getSelectedItem();
            String selectedCourseName = (String) courseDropdown.getSelectedItem();
            String gender = Objects.requireNonNull(genderTypeCombo.getSelectedItem()).toString();

            if (id.isEmpty() || name.isEmpty() || surname.isEmpty() || password.isEmpty() || selectedCourseName == null || selectedDepartmentName == null) {
                JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun!", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!Database.teachers.containsKey(id)) {
                Department department = Database.departments.values().stream()
                        .filter(dept -> dept.getName().equals(selectedDepartmentName))
                        .findFirst()
                        .orElse(null);
                Course course = Database.courses.values().stream()
                        .filter(c -> c.getName().equals(selectedCourseName))
                        .findFirst()
                        .orElse(null);

                if (department != null && course != null) {
                    Teacher teacher = new Teacher(id, name, surname, password, gender, department);
                    department.addTeacher(teacher);
                    course.addTeachers(teacher);
                    teacher.addCourse(course);
                    Database.teachers.put(id, teacher);
                    resultArea.setText("Öğretmen başarıyla eklendi: " + teacher.getFullName());
                    resultArea.setForeground(new Color(34, 139, 34)); // Yeşil yazı
                }
            } else {
                JOptionPane.showMessageDialog(this, "Bu ID zaten mevcut!", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Öğretmen silme
        deleteButton.addActionListener(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Lütfen silmek istediğiniz öğretmenin ID'sini girin!", "Hata", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (Database.teachers.containsKey(id)) {
                Database.teachers.remove(id);
                resultArea.setText("Öğretmen başarıyla silindi: ID = " + id);
                resultArea.setForeground(new Color(34, 139, 34)); // Yeşil yazı
            } else {
                JOptionPane.showMessageDialog(this, "Bu ID'ye ait öğretmen bulunamadı!", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(mainPanel, BorderLayout.CENTER);
    }
}
