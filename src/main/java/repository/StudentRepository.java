/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import model.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentRepository {


    public StudentRepository() {
        createTables();
    }

    private void createTables() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS students ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "name TEXT NOT NULL UNIQUE)");
            st.execute("CREATE TABLE IF NOT EXISTS scores ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "student_id INTEGER NOT NULL, "
                    + "skill TEXT NOT NULL, "
                    + "score INTEGER NOT NULL, "
                    + "FOREIGN KEY (student_id) REFERENCES students(id))");
        } catch (SQLException e) {
            throw new RuntimeException("Could not create tables: " + e.getMessage(), e);
        }
    }

    public boolean existsByName(String name) {
        String sql = "SELECT 1 FROM students WHERE LOWER(name) = LOWER(?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not check the student: " + e.getMessage(), e);
        }
    }

    public void save(Student student) {
        String insertStudent = "INSERT INTO students (name) VALUES (?)";
        String insertScore = "INSERT INTO scores (student_id, skill, score) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(insertStudent, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, student.getName());
                ps.executeUpdate();
                int studentId;
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    studentId = keys.getInt(1);
                }
                try (PreparedStatement ps2 = conn.prepareStatement(insertScore)) {
                    for (Map.Entry<String, Integer> e : student.getScores().entrySet()) {
                        ps2.setInt(1, studentId);
                        ps2.setString(2, e.getKey());
                        ps2.setInt(3, e.getValue());
                        ps2.executeUpdate();
                    }
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not save the student: " + e.getMessage(), e);
        }
    }

    public List<Student> findAll() {
        String sql = "SELECT s.id, s.name, sc.skill, sc.score "
                + "FROM students s LEFT JOIN scores sc ON sc.student_id = s.id "
                + "ORDER BY s.id, sc.id";
        Map<Integer, String> names = new LinkedHashMap<>();
        Map<Integer, Map<String, Integer>> allScores = new LinkedHashMap<>();
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                names.put(id, rs.getString("name"));
                allScores.computeIfAbsent(id, k -> new LinkedHashMap<>());
                String skill = rs.getString("skill");
                if (skill != null) {
                    allScores.get(id).put(skill, rs.getInt("score"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read the students: " + e.getMessage(), e);
        }
        List<Student> students = new ArrayList<>();
        for (Map.Entry<Integer, String> e : names.entrySet()) {
            students.add(new Student(e.getKey(), e.getValue(), allScores.get(e.getKey())));
        }
        return students;
    }

    public int count() {
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM students")) {
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) {
            throw new RuntimeException("Could not count the students: " + e.getMessage(), e);
        }
    }
}