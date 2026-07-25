package model;

public class Answer {

    private int id;
    private String studentName;
    private int questionId;
    private String selectedAnswer;
    private int marks;

    public Answer() {

    }

    public Answer(int id, String studentName, int questionId, String selectedAnswer, int marks) {
        this.id = id;
        this.studentName = studentName;
        this.questionId = questionId;
        this.selectedAnswer = selectedAnswer;
        this.marks = marks;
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

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

    public void setSelectedAnswer(String selectedAnswer) {
        this.selectedAnswer = selectedAnswer;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

}
