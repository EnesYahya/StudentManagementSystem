package gui;

import javax.swing.*;

import database.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.*;

public class TeacherPanel extends JFrame {
    public TeacherPanel(Teacher loggedInTeacher) {
        setTitle("Öğretmen Paneli");
        setSize(600, 700);
        setLocationRelativeTo(null); // Ekranın ortasında açılması için
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Üst Başlık Paneli
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("Öğretmen Paneli");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Ana Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 2, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Butonlar ve İkonlar
        JButton displayInfoButton = createButton("Bilgilerim", "icons/user.png");
        JButton enterStudentGradesButton = createButton("Sınav Notu Girme", "icons/enterExamGrade.png");
        JButton changePasswordButton = createButton("Şifremi Değiştir", "icons/changePassword.png");
        
        displayInfoButton.addActionListener(e -> new TeacherInfoFrame(loggedInTeacher).setVisible(true));
        enterStudentGradesButton.addActionListener(e -> new EnterGradeFrame(loggedInTeacher).setVisible(true));
        changePasswordButton.addActionListener(e -> new ChangePasswordFrame(loggedInTeacher).setVisible(true));
        
        // Butonları Panele Ekleme
        mainPanel.add(displayInfoButton);
        mainPanel.add(enterStudentGradesButton);
        mainPanel.add(changePasswordButton);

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
