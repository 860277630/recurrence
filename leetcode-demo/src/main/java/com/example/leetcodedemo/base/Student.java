package com.example.leetcodedemo.base;

public class Student {
    private Integer grade;
    private Integer score;
    private String name;

    public Student() {
    }

    public Student(int grade, int score, String name) {
        this.grade = grade;
        this.score = score;
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{grade=" + grade + ", score=" + score + ", name='" + name + "'}";
    }
}
