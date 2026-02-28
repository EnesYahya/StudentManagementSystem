package gui;

import database.*;
import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JFrame {
    private JTextField idField;
    private JPasswordField passwordField;
    private JComboBox<String> userTypeCombo;

    public LoginPanel() {
        setTitle("Login");
        setSize(400, 400); // Yükseklik arttırıldı, ikon için yer açıldı
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Pencere ekranın ortasında açılması için

        // Panel ve Layout
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 248, 255)); // Hafif mavi arka plan
        GroupLayout layout = new GroupLayout(mainPanel);
        mainPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Bileşenler
        // Giriş İkonu
        ImageIcon originalIcon = new ImageIcon("icons/login.png"); // İkonun yolunu girin
        Image scaledImage = originalIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH); // Boyut ayarı
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel iconLabel = new JLabel(scaledIcon);

        JLabel titleLabel = new JLabel("User Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel userTypeLabel = new JLabel("User Type:");
        userTypeLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        userTypeCombo = new JComboBox<>(new String[]{"Admin", "Teacher", "Student"});
        userTypeCombo.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel idLabel = new JLabel("ID:");
        idLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        idField = new JTextField(15);
        idField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 123, 255));
        loginButton.setForeground(Color.WHITE);

        // Zorunlu alan kontrolü ve giriş işlemi
        loginButton.addActionListener(e -> {
            String userType = (String) userTypeCombo.getSelectedItem();
            String id = idField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (id.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "ID ve Şifre zorunludur!", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (userType.equals("Admin") && Database.admins.containsKey(id)) {
                if (Database.admins.get(id).getPassword().equals(password)) {
                    new AdminPanel().setVisible(true);
                    dispose();
                    JOptionPane.showMessageDialog(null, "Welcome Admin!");
                } else JOptionPane.showMessageDialog(null, "Invalid Password");
            }
            // Teacher Login Check
            else if (userType.equals("Teacher") && Database.teachers.containsKey(id)) {
                if (Database.teachers.get(id).getPassword().equals(password)) {
                    Teacher loggedInTeacher = Database.teachers.get(id);
                    new TeacherPanel(loggedInTeacher).setVisible(true);
                    dispose();
                    JOptionPane.showMessageDialog(null, "Welcome Teacher " + loggedInTeacher.getFullName() + "!");
                } else JOptionPane.showMessageDialog(null, "Invalid Password");
            }
            // Student Login Check
            else if (userType.equals("Student") && Database.students.containsKey(id)) {
                if (Database.students.get(id).getPassword().equals(password)) {
                    Student loggedInStudent = Database.students.get(id);
                    new StudentPanel(loggedInStudent).setVisible(true);
                    dispose();
                    JOptionPane.showMessageDialog(null, "Welcome Student " + loggedInStudent.getFullName() + "!");
                } else JOptionPane.showMessageDialog(null, "Invalid Password");
            } else {
                JOptionPane.showMessageDialog(this, "Kullanıcı Bulunamadı!", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        // GroupLayout Ayarları
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(iconLabel)
                .addComponent(titleLabel)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(userTypeLabel)
                        .addComponent(idLabel)
                        .addComponent(passwordLabel))
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(userTypeCombo)
                        .addComponent(idField)
                        .addComponent(passwordField)))
                .addComponent(loginButton)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addComponent(iconLabel)
                .addGap(10)
                .addComponent(titleLabel)
                .addGap(20)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(userTypeLabel)
                    .addComponent(userTypeCombo))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(idLabel)
                    .addComponent(idField))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField))
                .addGap(20)
                .addComponent(loginButton)
        );

        add(mainPanel);
        setVisible(true);
    }
}
