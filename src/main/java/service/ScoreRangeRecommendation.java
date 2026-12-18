/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

public class ScoreRangeRecommendation implements RecommendationStrategy {

    @Override
    public String recommend(String skill, int score) {
        if (score < 50) {
            return "Needs urgent practice in " + skill + ".";
        } else if (score < 70) {
            return "Needs more practice in " + skill + ".";
        }
        return "Good level, keep practicing.";
    }
}
