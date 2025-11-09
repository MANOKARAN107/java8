package com.thread.sleep;

/**
 * Question.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread.sleep
 * @created Feb 20, 2025
 */
public class Question {

    public enum Difficulty {
        EASY, MEDIUM, HARD;
    }

    private String question;

    private Difficulty difficulty;

    public Question(Difficulty difficulty, String question) {
        this.question = question;
        this.difficulty = difficulty;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }
}
