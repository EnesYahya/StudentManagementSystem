// ADMİN PANELİ

package gui;

import database.Database;
import database.Department;
import database.Student;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StudentManagementFrame extends JFrame {
    private JList<Department> departmentList;

    public StudentManagementFrame() {
        setTitle("Öğrenci Ekle/Sil");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Arka plan rengi
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(230, 240, 255));
        add(mainPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // ID Alanı
        JLabel idLabel = new JLabel("ID:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(idLabel, gbc);

        JTextField idField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 0;
        mainPanel.add(idField, gbc);

        // İsim Alanı
        JLabel nameLabel = new JLabel("İsim:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        mainPanel.add(nameField, gbc);

        // Soyisim Alanı
        JLabel surnameLabel = new JLabel("Soyisim:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(surnameLabel, gbc);

        JTextField surnameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        mainPanel.add(surnameField, gbc);

        // Şifre Alanı
        JLabel passwordLabel = new JLabel("Şifre:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(passwordLabel, gbc);

        JTextField passwordField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 3;
        mainPanel.add(passwordField, gbc);

        // Bölüm Alanı
        JLabel departmentLabel = new JLabel("Bölüm:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        mainPanel.add(departmentLabel, gbc);

        departmentList = new JList<>(Database.departments.values().toArray(new Department[0]));
        departmentList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane departmentScrollPane = new JScrollPane(departmentList);
        departmentScrollPane.setPreferredSize(new Dimension(200, 100));
        gbc.gridx = 1;
        gbc.gridy = 4;
        mainPanel.add(departmentScrollPane, gbc);

        // Okul No Alanı
        JLabel schoolNumberLabel = new JLabel("Okul No:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        mainPanel.add(schoolNumberLabel, gbc);

        JTextField schoolNumberField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 5;
        mainPanel.add(schoolNumberField, gbc);

        // Cinsiyet Alanı
        JLabel genderLabel = new JLabel("Cinsiyet:");
        gbc.gridx = 0;
        gbc.gridy = 6;
        mainPanel.add(genderLabel, gbc);

        JComboBox<String> genderTypeCombo = new JComboBox<>(new String[]{"Erkek", "Kadın"});
        gbc.gridx = 1;
        gbc.gridy = 6;
        mainPanel.add(genderTypeCombo, gbc);

        // Ekle Butonu
        JButton addButton = new JButton("Ekle");
        addButton.setBackground(new Color(0, 153, 76));
        addButton.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 7;
        mainPanel.add(addButton, gbc);

        // Sil Butonu
        JButton deleteButton = new JButton("Sil");
        deleteButton.setBackground(new Color(204, 0, 0));
        deleteButton.setForeground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 7;
        mainPanel.add(deleteButton, gbc);

        // Sonuç Alanı
        JTextArea resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        mainPanel.add(new JScrollPane(resultArea), gbc);

        // Ekleme İşlemi
        addButton.addActionListener(e -> {
            String id = idField.getText();
            String name = nameField.getText();
            String surname = surnameField.getText();
            String password = passwordField.getText();
            List<Department> selectedDepartments = departmentList.getSelectedValuesList();
            String schoolNumber = schoolNumberField.getText();
            String gender = genderTypeCombo.getSelectedItem().toString();

            if (id.isEmpty() || name.isEmpty() || surname.isEmpty() || password.isEmpty() || schoolNumber.isEmpty() || selectedDepartments.isEmpty()) {
                resultArea.setText("Lütfen tüm alanları doldurun.");
                return;
            }

            if (Database.students.containsKey(id)) {
                resultArea.setText("Bu ID ile zaten bir öğrenci mevcut.");
                return;
            }

            Student student = new Student(id, name, surname, password, gender, schoolNumber);
            for (Department department : selectedDepartments) {
                student.addDepartment(department);
                department.addStudent(student);
            }

            Database.students.put(id, student);
            resultArea.setText("Öğrenci başarıyla eklendi: " + id + " " + name + " " + surname);
        });

        // Silme İşlemi
        deleteButton.addActionListener(e -> {
            String id = idField.getText();

            if (id.isEmpty()) {
                resultArea.setText("Lütfen silinecek öğrencinin ID'sini girin.");
                return;
            }

            if (!Database.students.containsKey(id)) {
                resultArea.setText("Bu ID ile kayıtlı öğrenci bulunamadı.");
                return;
            }

            Database.students.remove(id);
            resultArea.setText("Öğrenci başarıyla silindi: " + id);
        });
    }
}
