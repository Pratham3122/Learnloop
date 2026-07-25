package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Answer;

public class AnswerDAO {

    Connection con;

    public AnswerDAO() {
        con = DBConnection.getConnection();
    }

    // Save Answer
    public boolean saveAnswer(String studentName, int questionId, String selectedAnswer, int marks) {

        try {

            String sql = "INSERT INTO quiz_answers(student_name, question_id, selected_answer, marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, studentName);
            ps.setInt(2, questionId);
            ps.setString(3, selectedAnswer);
            ps.setInt(4, marks);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Get Answers By Student
    public ArrayList<Answer> getAnswersByStudent(String studentName) {

        ArrayList<Answer> answerList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM quiz_answers WHERE student_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, studentName);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Answer answer = new Answer();

                answer.setId(rs.getInt("id"));
                answer.setStudentName(rs.getString("student_name"));
                answer.setQuestionId(rs.getInt("question_id"));
                answer.setSelectedAnswer(rs.getString("selected_answer"));
                answer.setMarks(rs.getInt("marks"));

                answerList.add(answer);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return answerList;

    }

}
