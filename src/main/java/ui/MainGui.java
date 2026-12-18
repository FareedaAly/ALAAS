/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import model.Student;
import service.AssessmentService;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class MainGui {

    private final AssessmentService service = new AssessmentService();
    private final JTextField nameField = new JTextField(20);
    private final JTextField[] scoreFields = new JTextField[AssessmentService.SKILLS.length];
    private final JTextArea output = new JTextArea(14, 40);
    private final JLabel message = new JLabel(" ");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGui().show());
    }

    private void show() {
        JFrame frame = new JFrame("ALAAS - Arabic Language Assessment and Analytics System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 6, 12));
        form.add(new JLabel("Student name"));
        form.add(nameField);
        for (int i = 0; i < scoreFields.length; i++) {
            scoreFields[i] = new JTextField(5);
            form.add(new JLabel(AssessmentService.SKILLS[i] + " (0-100)"));
            form.add(scoreFields[i]);
        }

        JButton saveButton = new JButton("Save student");
        JButton reportButton = new JButton("Show report");
        saveButton.addActionListener(e -> save());
        reportButton.addActionListener(e -> showReport());
        JPanel buttons = new JPanel();
        buttons.add(saveButton);
        buttons.add(reportButton);

        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(6, 12, 12, 12));
        bottom.add(message, BorderLayout.NORTH);
        bottom.add(new JScrollPane(output), BorderLayout.CENTER);

        frame.add(top, BorderLayout.NORTH);
        frame.add(bottom, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void save() {
        String name = nameField.getText().trim();
        String error = service.checkName(name);
        if (error != null) {
            message.setText(error);
            return;
        }

        Map<String, Integer> scores = new LinkedHashMap<>();
        for (int i = 0; i < scoreFields.length; i++) {
            Integer score = service.parseScore(scoreFields[i].getText());
            if (score == null) {
                message.setText(AssessmentService.SKILLS[i] + ": please enter a number from 0 to 100.");
                return;
            }
            scores.put(AssessmentService.SKILLS[i], score);
        }

        service.register(name, scores);
        message.setText("Saved.");
        nameField.setText("");
        for (JTextField field : scoreFields) {
            field.setText("");
        }
    }

    private void showReport() {
        StringBuilder sb = new StringBuilder();
        List<Student> students = service.getAllStudents();
        for (Student student : students) {
            String strongest = service.strongestSkill(student);
            String weakest = service.weakestSkill(student);
            sb.append("Report: ").append(student.getName()).append("\n");
            sb.append(String.format(Locale.US, "Overall average: %.1f%%", service.average(student))).append("\n");
            sb.append("Strongest skill: ").append(strongest)
              .append(" (").append(student.getScores().get(strongest)).append(")\n");
            sb.append("Weakest skill: ").append(weakest)
              .append(" (").append(student.getScores().get(weakest)).append(")\n");
            sb.append("Recommendation: ").append(service.recommendation(student)).append("\n\n");
        }
        sb.append("Total students registered: ").append(service.getTotalStudents());
        output.setText(sb.toString());
        message.setText(" ");
    }
}