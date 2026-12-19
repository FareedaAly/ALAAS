package controller;

import model.Student;
import service.AssessmentService;
import ui.ConsoleView;

import java.util.LinkedHashMap;
import java.util.Map;

public class StudentController {

    private final AssessmentService service;
    private final ConsoleView view;

    public StudentController(AssessmentService service, ConsoleView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        while (true) {
            String name = view.askName();
            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            String error = service.checkName(name);
            if (error != null) {
                view.showMessage(error);
                continue;
            }

            Map<String, Integer> scores = new LinkedHashMap<>();
            for (String skill : AssessmentService.SKILLS) {
                Integer score = null;
                while (score == null) {
                    score = service.parseScore(view.askScore(skill));
                    if (score == null) {
                        view.showMessage("Please enter a number from 0 to 100.");
                    }
                }
                scores.put(skill, score);
            }

            service.register(name, scores);
            view.showMessage("Saved.");
        }

        for (Student student : service.getAllStudents()) {
            view.showReport(student,
                    service.average(student),
                    service.strongestSkill(student),
                    service.weakestSkill(student),
                    service.recommendation(student));
        }
        view.showTotal(service.getTotalStudents());
        view.close();
    }
}
