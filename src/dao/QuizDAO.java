package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Question;

public class QuizDAO {

    Connection con;

    public QuizDAO() {

        con = DBConnection.getConnection();

    }

    // Add Question
    public boolean addQuestion(String subject, String question,
                               String option1, String option2,
                               String option3, String option4,
                               String correctAnswer) {

        try {

            String sql = "INSERT INTO questions(subject, question, option1, option2, option3, option4, correct_answer) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subject);
            ps.setString(2, question);
            ps.setString(3, option1);
            ps.setString(4, option2);
            ps.setString(5, option3);
            ps.setString(6, option4);
            ps.setString(7, correctAnswer);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    public boolean addQuestion(Question q) {
        return addQuestion(q.getSubject(), q.getQuestion(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4(), q.getCorrectAnswer());
    }

    // Update Question
    public boolean updateQuestion(int id, String subject, String question,
                                  String option1, String option2,
                                  String option3, String option4,
                                  String correctAnswer) {

        try {

            String sql = "UPDATE questions SET subject=?, question=?, option1=?, option2=?, option3=?, option4=?, correct_answer=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subject);
            ps.setString(2, question);
            ps.setString(3, option1);
            ps.setString(4, option2);
            ps.setString(5, option3);
            ps.setString(6, option4);
            ps.setString(7, correctAnswer);
            ps.setInt(8, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    public boolean updateQuestion(Question q) {
        return updateQuestion(q.getId(), q.getSubject(), q.getQuestion(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4(), q.getCorrectAnswer());
    }

    // Delete Question
    public boolean deleteQuestion(int id) {

        try {

            String sql = "DELETE FROM questions WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Get All Questions
    public ArrayList<Question> getAllQuestions() {

        ArrayList<Question> questionList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM questions";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Question q = new Question();

                q.setId(rs.getInt("id"));
                q.setSubject(rs.getString("subject"));
                q.setQuestion(rs.getString("question"));
                q.setOption1(rs.getString("option1"));
                q.setOption2(rs.getString("option2"));
                q.setOption3(rs.getString("option3"));
                q.setOption4(rs.getString("option4"));
                q.setCorrectAnswer(rs.getString("correct_answer"));

                questionList.add(q);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return questionList;

    }

    // Get Questions By Subject
    public ArrayList<Question> getQuestionsBySubject(String subject) {

        ArrayList<Question> questionList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM questions WHERE subject=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subject);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Question q = new Question();

                q.setId(rs.getInt("id"));
                q.setSubject(rs.getString("subject"));
                q.setQuestion(rs.getString("question"));
                q.setOption1(rs.getString("option1"));
                q.setOption2(rs.getString("option2"));
                q.setOption3(rs.getString("option3"));
                q.setOption4(rs.getString("option4"));
                q.setCorrectAnswer(rs.getString("correct_answer"));

                questionList.add(q);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return questionList;

    }

    // Get Distinct Subjects
    public ArrayList<String> getDistinctSubjects() {

        ArrayList<String> subjects = new ArrayList<>();

        try {

            String sql = "SELECT DISTINCT subject FROM questions";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                subjects.add(rs.getString("subject"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return subjects;

    }

}
