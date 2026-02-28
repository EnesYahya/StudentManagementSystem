// ÖĞRENCİ PANELİ

package gui;

import database.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.util.ArrayList;

public class CourseSelectionFrame extends JFrame {
    private ArrayList<Course> selectedCourses = new ArrayList<>();

    public CourseSelectionFrame(Student loggedInStudent) {
        setTitle("Ders Seçimi");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        // Arka plan rengi
        getContentPane().setBackground(new Color(224, 247, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Bölüm Dropdown
        JLabel departmentLabel = new JLabel("Bölümler:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(departmentLabel, gbc);

        JComboBox<String> departmentDropdown = new JComboBox<>();
        for (Department department : loggedInStudent.getDepartments()) {
            departmentDropdown.addItem(department.getName());
        }
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(departmentDropdown, gbc);

        JLabel availableCoursesLabel = new JLabel("Alabileceğiniz Dersler:");
        gbc.gridy = 2;
        add(availableCoursesLabel, gbc);

        JPanel coursePanel = new JPanel();
        coursePanel.setLayout(new BoxLayout(coursePanel, BoxLayout.Y_AXIS));
        coursePanel.setBackground(new Color(240, 248, 255)); // Çok hafif mavi
        JScrollPane courseScrollPane = new JScrollPane(coursePanel);
        courseScrollPane.setPreferredSize(new Dimension(400, 200));
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        add(courseScrollPane, gbc);

        JButton finalizeSelectionButton = new JButton("Seçimi Tamamla");
        finalizeSelectionButton.setBackground(new Color(70, 130, 180)); // Çelik mavi
        finalizeSelectionButton.setForeground(Color.WHITE);
        finalizeSelectionButton.setFocusPainted(false);
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        add(finalizeSelectionButton, gbc);

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        JScrollPane resultScrollPane = new JScrollPane(resultArea);
        resultScrollPane.setPreferredSize(new Dimension(400, 100));
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        add(resultScrollPane, gbc);

        // Dersleri Yükle
        Runnable loadCourses = () -> {
            coursePanel.removeAll(); // Önceki dersleri temizle
            selectedCourses.clear(); // Seçilen ders listesini sıfırla
            if (departmentDropdown.getSelectedItem() != null) {
                String selectedDepartmentName = departmentDropdown.getSelectedItem().toString();
                for (Department department : loggedInStudent.getDepartments()) {
                    if (department.getName().equals(selectedDepartmentName)) {
                        for (Course course : department.getCourses()) {
                            JCheckBox courseCheckbox = new JCheckBox(course.getName());
                            courseCheckbox.setBackground(new Color(240, 248, 255));
                            courseCheckbox.addItemListener(e -> {
                                if (e.getStateChange() == ItemEvent.SELECTED) {
                                    selectedCourses.add(course);
                                } else {
                                    selectedCourses.remove(course);
                                }
                            });
                            coursePanel.add(courseCheckbox);
                        }
                    }
                }
            }
            coursePanel.revalidate();
            coursePanel.repaint();
        };

        // İlk render sırasında dersleri yükle
        if (loggedInStudent.getDepartments().size() > 0) {
            departmentDropdown.setSelectedIndex(0); // İlk bölümü seç
            loadCourses.run(); // İlk bölümün derslerini yükle
        }

        // Dropdown değiştiğinde dersleri güncelle
        departmentDropdown.addActionListener(e -> loadCourses.run());

        finalizeSelectionButton.addActionListener(e -> {
            if (selectedCourses.isEmpty()) {
                resultArea.setText("Lütfen ders seçimi yapın.");
                return;
            }

            StringBuilder feedback = new StringBuilder("");

            for (Course selectedCourse : selectedCourses) {
                // Öğrencinin zaten bu derste kaydı olup olmadığını kontrol et
                if (loggedInStudent.getEnrolledCourses().contains(selectedCourse)) {
                    feedback.append("- ").append(selectedCourse.getName()).append(" (Bu derste zaten kaydınız var!)\n");
                } else {
                    // Yeni ders kaydı için gerekli işlemleri yap
                    loggedInStudent.enrollCourse(selectedCourse);
                    selectedCourse.addStudents(loggedInStudent);
                    selectedCourse.getAssignedTeacher().addStudent(loggedInStudent);
                    feedback.append("- ").append(selectedCourse.getName()).append(" (Derse kaydoldunuz!)\n");
                }
            }
            resultArea.setText(feedback.toString());
        });
    }
}
