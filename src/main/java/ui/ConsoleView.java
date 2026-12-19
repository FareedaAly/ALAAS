package ui;

import model.Student;

import java.util.Locale;
import java.util.Scanner;

public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);

    public String askName() {
        System.out.print("Student name (or exit): ");
        return scanner.nextLine().trim();
    }

    public String askScore(String skill) {
        System.out.print(skill + " (0-100): ");
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showReport(Student student, double average, String strongest,
                           String weakest, String recommendation) {
        System.out.println();
        System.out.println("Report: " + student.getName());
        System.out.println(String.format(Locale.US, "Overall average: %.1f%%", average));
        System.out.println("Strongest skill: " + strongest + " (" + student.getScores().get(strongest) + ")");
        System.out.println("Weakest skill: " + weakest + " (" + student.getScores().get(weakest) + ")");
        System.out.println("Recommendation: " + recommendation);
    }

    public void showTotal(int total) {
        System.out.println();
        System.out.println("Total students registered: " + total);
    }

    public void close() {
        scanner.close();
    }
}
