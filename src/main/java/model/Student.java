/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Map;

public class Student {

    private int id;
    private String name;
    private Map<String, Integer> scores;
    public Student(int id, String name, Map<String, Integer> scores) {
        this.id = id;
        this.name = name;
        this.scores = scores;
    }

    public Student(String name, Map<String, Integer> scores) {
        this(0, name, scores);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getScores() {
        return scores;
    }
}