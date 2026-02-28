// ŞİFRE DEĞİŞTİRME EKRANI

package gui;

import database.User;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordFrame extends JFrame {
    public ChangePasswordFrame(User loggedInUser) {
        setTitle("Şifre Değiştir");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel ve layout
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 248, 255)); // Hafif mavi arka plan
        GroupLayout layout = new GroupLayout(mainPanel);
        mainPanel.setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Bileşenler
        JLabel oldPasswordLabel = new JLabel("Eski Şifre:");
        oldPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPasswordField oldPasswordField = new JPasswordField(15);
        oldPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel newPasswordLabel = new JLabel("Yeni Şifre:");
        newPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPasswordField newPasswordField = new JPasswordField(15);
        newPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton changePasswordButton = new JButton("Şifreyi Değiştir");
        changePasswordButton.setFont(new Font("Arial", Font.BOLD, 14));
        changePasswordButton.setBackground(new Color(0, 123, 255)); // Mavi buton
        changePasswordButton.setForeground(Color.WHITE); // Beyaz yazı

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.ITALIC, 12));
        resultArea.setForeground(new Color(34, 139, 34)); // Yeşil yazı
        resultArea.setBackground(new Color(245, 245, 245)); // Hafif gri arka plan
        resultArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // ActionListener
        changePasswordButton.addActionListener(e -> {
            String oldPassword = new String(oldPasswordField.getPassword()).trim();
            String newPassword = new String(newPasswordField.getPassword()).trim();

            if (oldPassword.isEmpty() || newPassword.isEmpty()) {
                resultArea.setText("Eski ve yeni şifre alanları zorunludur.");
                resultArea.setForeground(Color.RED); // Kırmızı yazı
            } else if (loggedInUser.getPassword().equals(oldPassword)) {
                loggedInUser.changePassword(newPassword);
                resultArea.setText("Şifre başarıyla değiştirildi.");
                resultArea.setForeground(new Color(34, 139, 34)); // Yeşil yazı
            } else {
                resultArea.setText("Eski şifre yanlış veya yeni şifre girmelisiniz.");
                resultArea.setForeground(Color.RED); // Kırmızı yazı
            }
        });

        // GroupLayout konfigürasyonu
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addComponent(oldPasswordLabel)
                    .addComponent(newPasswordLabel)
                    .addComponent(changePasswordButton))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(oldPasswordField)
                    .addComponent(newPasswordField)
                    .addComponent(resultArea))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(oldPasswordLabel)
                    .addComponent(oldPasswordField))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(newPasswordLabel)
                    .addComponent(newPasswordField))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(changePasswordButton)
                    .addComponent(resultArea))
        );

        add(mainPanel);
        setVisible(true);
    }
}
