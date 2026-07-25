package model;

public class Student extends User {

    private String course;
    private int semester;
    private int points;

    public Student() {

    }

    public Student(String course, int semester, int points) {
        this.course = course;
        this.semester = semester;
        this.points = points;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

}