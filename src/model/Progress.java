package model;

public class Progress {

    private int id;
    private String studentName;
    private String subject;
    private int marks;
    private double percentage;
    private int notesCompleted;

    public Progress() {

    }

    public Progress(int id, String studentName, String subject, int marks, double percentage) {
        this.id = id;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.percentage = percentage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
    public int getNotesCompleted() { return notesCompleted; }
    public void setNotesCompleted(int notesCompleted) { this.notesCompleted = notesCompleted; }

}
