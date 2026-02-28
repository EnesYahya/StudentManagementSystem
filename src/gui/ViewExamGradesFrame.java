// ÖĞRENCİ PANELİ

package gui;

import database.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ViewExamGradesFrame extends JFrame {
    public ViewExamGradesFrame(Student loggedInStudent) {
        setTitle("Sınav Sonuçları");
        setSize(1200, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Tablo modeli oluştur
        String[] columnNames = {"Ders ID", "Ders Adı", "Vize Notu", "Final Notu"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        // Verileri tabloya ekle
        Map<Course, Grade> courseGrades = loggedInStudent.getCourseGrades();
        for (Map.Entry<Course, Grade> entry : courseGrades.entrySet()) {
            Course course = entry.getKey();
            Grade grade = entry.getValue();

            model.addRow(new Object[]{
                course.getId(),
                course.getName(),
                grade.getMidtermGrade(),
                grade.getFinalGrade()
            });
        }

        // Tabloyu oluştur ve panele ekle
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Kapatma butonu
        JButton closeButton = new JButton("Kapat");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);
    }
}
