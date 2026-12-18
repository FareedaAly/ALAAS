/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import model.Student;
import repository.StudentRepository;

import java.util.List;
import java.util.Map;

public class AssessmentService {

    public static final String[] SKILLS = {
        "Speaking", "Writing", "Vocabulary", "Grammar (Nahw)", "Reading", "Listening"
    };

    private final StudentRepository repository;
    private final RecommendationStrategy strategy;

    public AssessmentService() {
        this(new StudentRepository());
    }
    
    public AssessmentService(StudentRepository repository) {
        this(repository, new ScoreRangeRecommendation());
    }

    public AssessmentService(StudentRepository repository, RecommendationStrategy strategy) {
        this.repository = repository;
        this.strategy = strategy;
    }

    // Returns an error message, or null if the name is valid
    public String checkName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Name cannot be empty.";
        }
        if (repository.existsByName(name.trim())) {
            return "This student is already saved.";
        }
        return null;
    }

    // Returns the score, or null if the input is not a number from 0 to 100
    public Integer parseScore(String input) {
        try {
            int score = Integer.parseInt(input.trim());
            if (score >= 0 && score <= 100) {
                return score;
            }
            return null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void register(String name, Map<String, Integer> scores) {
        repository.save(new Student(name.trim(), scores));
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public int getTotalStudents() {
        return repository.count();
    }

    public double average(Student student) {
        int sum = 0;
        for (int score : student.getScores().values()) {
            sum += score;
        }
        return (double) sum / student.getScores().size();
    }

    public String strongestSkill(Student student) {
        String best = null;
        for (Map.Entry<String, Integer> e : student.getScores().entrySet()) {
            if (best == null || e.getValue() > student.getScores().get(best)) {
                best = e.getKey();
            }
        }
        return best;
    }

    public String weakestSkill(Student student) {
        String worst = null;
        for (Map.Entry<String, Integer> e : student.getScores().entrySet()) {
            if (worst == null || e.getValue() < student.getScores().get(worst)) {
                worst = e.getKey();
            }
        }
        return worst;
    }

    public String recommendation(Student student) {
        String skill = weakestSkill(student);
        int score = student.getScores().get(skill);
        return strategy.recommend(skill, score);
    }
}