// ÖĞRETMEN PANELİ

package gui;

import database.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EnterGradeFrame extends JFrame {
    public EnterGradeFrame(Teacher loggedInTeacher) {
        setTitle("Öğrenci Not Girişi");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel courseLabel = new JLabel("Dersler:");
        courseLabel.setBounds(20, 20, 200, 25);
        add(courseLabel);

        JComboBox<String> courseDropdown = new JComboBox<>();
        for (Course course : loggedInTeacher.getAssignedCourses()) {
            courseDropdown.addItem(course.getName());
        }
        courseDropdown.setBounds(20, 50, 200, 30);
        add(courseDropdown);

        // Tablo modeli oluştur
        String[] columnNames = {"ID", "Ad", "Soyad", "Öğrenci Numarası", "Bölümler", "Vize Notu", "Final Notu"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5 || column == 6; // Sadece "Vize Notu" ve "Final Notu" sütunları düzenlenebilir
            }
        };

        // Tabloyu oluştur ve panele ekle
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 100, 1150, 400);
        add(scrollPane);

        // Derslere göre öğrencileri yükleme işlemi
        Runnable loadStudents = () -> {
            model.setRowCount(0); // Mevcut satırları temizle
            if (courseDropdown.getSelectedItem() != null) {
                String selectedCourseName = courseDropdown.getSelectedItem().toString();
                for (Course course : loggedInTeacher.getAssignedCourses()) {
                    if (course.getName().equals(selectedCourseName)) {
                        for (Student student : course.getStudents()) {
                            List<Department> departmentList = student.getDepartments();
                            String departments = departmentList.stream()
                                    .map(Department::getName)
                                    .reduce((c1, c2) -> c1 + ", " + c2)
                                    .orElse("Bölüm Yok");

                            Grade grade = student.getCourseGrades().get(course);
                            String midtermGrade = grade != null ? grade.getMidtermGrade() : "";
                            String finalGrade = grade != null ? grade.getFinalGrade() : "";

                            model.addRow(new Object[]{
                                    student.getId(),
                                    student.getName(),
                                    student.getSurname(),
                                    student.getSchoolNumber(),
                                    departments,
                                    midtermGrade,
                                    finalGrade
                            });
                        }
                    }
                }
            }
        };

        // İlk render sırasında dersleri yükle
        if (loggedInTeacher.getAssignedCourses().size() > 0) {
            courseDropdown.setSelectedIndex(0); // İlk dersi seç
            loadStudents.run();
        }

        // Dropdown değiştiğinde öğrencileri güncelle
        courseDropdown.addActionListener(e -> loadStudents.run());

        // Kaydet butonu
        JButton saveButton = new JButton("Notları Kaydet");
        saveButton.setBounds(20, 520, 150, 30);
        saveButton.addActionListener(e -> {
            for (int i = 0; i < model.getRowCount(); i++) {
                String studentId = model.getValueAt(i, 0).toString();
                String midtermInput = model.getValueAt(i, 5).toString();
                String finalInput = model.getValueAt(i, 6).toString();

                try {
                    Integer midtermGrade = midtermInput.isEmpty() ? null : Integer.parseInt(midtermInput);
                    Integer finalGrade = finalInput.isEmpty() ? null : Integer.parseInt(finalInput);

                    Student student = Database.students.get(studentId);
                    if (student != null) {
                        Course selectedCourse = loggedInTeacher.getAssignedCourses().stream()
                                .filter(c -> c.getName().equals(courseDropdown.getSelectedItem().toString()))
                                .findFirst()
                                .orElse(null);

                        if (selectedCourse != null) {
                            Grade grade = student.getCourseGrades().get(selectedCourse);
                                grade = new Grade(midtermGrade, finalGrade);
                                student.getCourseGrades().put(selectedCourse, grade);
                                JOptionPane.showMessageDialog(this, "Notlar başarıyla kaydedildi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                           // grade.setMidtermGrade(midtermGrade != null ? midtermGrade : grade.getMidtermGrade());
                           // grade.setFinalGrade(finalGrade != null ? finalGrade : grade.finalGrade());
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Geçersiz not girişi: Vize veya Final sütununda hata var!", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        add(saveButton);

        // Kapatma butonu
        JButton closeButton = new JButton("Kapat");
        closeButton.setBounds(200, 520, 150, 30);
        closeButton.addActionListener(e -> dispose());
        add(closeButton);
    }
}
