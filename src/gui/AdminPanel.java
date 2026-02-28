package gui;

import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JFrame {
    public AdminPanel() {
        setTitle("Admin Paneli");
        setSize(600, 700);
        setLocationRelativeTo(null); // Ekranın ortasında açılması için
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Üst Başlık Paneli
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("Admin Paneli");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Ana Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 2, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Butonlar ve İkonlar
        JButton teacherButton = createButton("Öğretmen Ekle/Sil", "icons/addTeacher.png");
        JButton studentButton = createButton("Öğrenci Ekle/Sil", "icons/addStudent.png");
        JButton courseButton = createButton("Ders Ekle/Sil", "icons/addCourse.png");
        JButton assignButton = createButton("Derse Öğretmen Ata", "icons/assignTeacher.png");
        JButton displayTeachersButton = createButton("Tüm Öğretmenler", "icons/teachers.png");
        JButton displayStudentsButton = createButton("Tüm Öğrenciler", "icons/students.png");
        JButton displayDepartmentsButton = createButton("Tüm Bölümler", "icons/departments.png");
        JButton displayCoursesButton = createButton("Tüm Dersler", "icons/courses.png");
        
        teacherButton.addActionListener(e -> new TeacherManagementFrame().setVisible(true));
        studentButton.addActionListener(e -> new StudentManagementFrame().setVisible(true));
        courseButton.addActionListener(e -> new CourseManagementFrame().setVisible(true));
        assignButton.addActionListener(e -> new AssignTeacherFrame().setVisible(true));
        displayTeachersButton.addActionListener(e -> new DisplayAllTeachers().setVisible(true));
        displayStudentsButton.addActionListener(e -> new DisplayAllStudents().setVisible(true));
        displayDepartmentsButton.addActionListener(e -> new DisplayAllDepartments().setVisible(true));
        displayCoursesButton.addActionListener(e -> new DisplayAllCourses().setVisible(true));

        // Butonları Panele Ekleyin
        mainPanel.add(teacherButton);
        mainPanel.add(studentButton);
        mainPanel.add(courseButton);
        mainPanel.add(assignButton);
        mainPanel.add(displayTeachersButton);
        mainPanel.add(displayStudentsButton);
        mainPanel.add(displayDepartmentsButton);
        mainPanel.add(displayCoursesButton);

        add(mainPanel, BorderLayout.CENTER);

        // Çıkış Butonu
        JButton logoutButton = new JButton("Çıkış Yap");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setBackground(Color.RED);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(e -> {
            dispose(); // AdminPanel'i kapat
            new LoginPanel().setVisible(true); // Login ekranına geri dön
        });
        JPanel logoutPanel = new JPanel();
        logoutPanel.add(logoutButton);
        add(logoutPanel, BorderLayout.SOUTH);
    }

    // Buton Oluşturma Yardımcı Metodu
    private JButton createButton(String text, String iconPath) {
        // İkon boyutunu ayarlamak için ImageIcon ve Image kullanıyoruz
        ImageIcon icon = new ImageIcon(iconPath);
        Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH); // 30x30 ikon boyutu
        icon = new ImageIcon(scaledImage);

        // Buton oluşturma ve özelliklerini ayarlama
        JButton button = new JButton(text, icon);
        button.setHorizontalAlignment(SwingConstants.LEFT); // İkonu sola sabitlemek
        button.setHorizontalTextPosition(SwingConstants.RIGHT); // Metni ikonun sağına sabitler
        button.setIconTextGap(10); // İkon ve metin arasındaki boşluk
        button.setFocusPainted(false); // Odaklandığında kenarlığı göstermesin
        button.setFont(new Font("Arial", Font.PLAIN, 14)); // Metin fontu ve boyutu
        button.setPreferredSize(new Dimension(240, 50)); // Sabit buton boyutu

        // Sabit ikon pozisyonu sağlamak için boşluk ekliyoruz
        button.setMargin(new Insets(0, 20, 0, 0)); // Sol taraftan boşluk (ikon için)

        // Metnin tek satırda kalmasını zorunlu kılmak için tooltip ekleyebilirsiniz
        button.setToolTipText(text); // Uzun metin durumunda gösterilecek bilgi
        button.setText("<html><div style='white-space: nowrap;'>" + text + "</div></html>"); // Tek satır metin

        return button;
    }

}
