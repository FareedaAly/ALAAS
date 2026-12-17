/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import model.Student;
import repository.StudentRepository;
import service.AssessmentService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AssessmentService service = new AssessmentService(new StudentRepository());

        while (true) {
            System.out.print("Student name (or exit): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            String error = service.checkName(name);
            if (error != null) {
                System.out.println(error);
                continue;
            }

            Map<String, Integer> scores = new LinkedHashMap<>();
            for (String skill : AssessmentService.SKILLS) {
                Integer score = null;
                while (score == null) {
                    System.out.print(skill + " (0-100): ");
                    score = service.parseScore(scanner.nextLine());
                    if (score == null) {
                        System.out.println("Please enter a number from 0 to 100.");
                    }
                }
                scores.put(skill, score);
            }

            service.register(name, scores);
            System.out.println("Saved.");
        }

        List<Student> students = service.getAllStudents();
        for (Student student : students) {
            String strongest = service.strongestSkill(student);
            String weakest = service.weakestSkill(student);

            System.out.println();
            System.out.println("Report: " + student.getName());
            System.out.println(String.format(Locale.US, "Overall average: %.1f%%", service.average(student)));
            System.out.println("Strongest skill: " + strongest + " (" + student.getScores().get(strongest) + ")");
            System.out.println("Weakest skill: " + weakest + " (" + student.getScores().get(weakest) + ")");
            System.out.println("Recommendation: " + service.recommendation(student));
        }

        System.out.println();
        System.out.println("Total students registered: " + service.getTotalStudents());
        scanner.close();
    }
}