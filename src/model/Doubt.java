package model;

public class Doubt {

    private int id;
    private String studentName;
    private String subject;
    private String question;
    private String answer;

    public Doubt() {

    }

    public Doubt(int id, String studentName, String subject, String question, String answer) {
        this.id = id;
        this.studentName = studentName;
        this.subject = subject;
        this.question = question;
        this.answer = answer;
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

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

}
