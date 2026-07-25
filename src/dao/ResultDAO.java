package dao;

import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import model.QuizResult;

public class ResultDAO {
    public boolean saveResult(String studentName, String subject, int marks, int totalMarks, double percentage) {
        String sql = "INSERT INTO quiz_results(student_name, subject, marks, total_marks, percentage) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return false;
            try (PreparedStatement ps = con.prepareStatement(sql); PreparedStatement leaderboard = con.prepareStatement("INSERT INTO leaderboard(student_name,total_score,highest_score) VALUES(?,?,?) ON DUPLICATE KEY UPDATE total_score=total_score+VALUES(total_score), highest_score=GREATEST(highest_score,VALUES(highest_score))")) {
                con.setAutoCommit(false);
                ps.setString(1, studentName); ps.setString(2, subject); ps.setInt(3, marks); ps.setInt(4, totalMarks); ps.setDouble(5, percentage);
                boolean saved = ps.executeUpdate() == 1;
                leaderboard.setString(1, studentName); leaderboard.setInt(2, marks); leaderboard.setInt(3, marks); leaderboard.executeUpdate();
                con.commit(); return saved;
            } catch (SQLException e) { con.rollback(); throw e; }
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    public ArrayList<QuizResult> getResultsByStudent(String studentName) {
        ArrayList<QuizResult> results = new ArrayList<>();
        String sql = "SELECT id, student_name, subject, marks, total_marks, percentage FROM quiz_results WHERE student_name=? ORDER BY id DESC";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) return results;
            ps.setString(1, studentName);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) { QuizResult r = new QuizResult(); r.setId(rs.getInt("id")); r.setStudentName(rs.getString("student_name")); r.setSubject(rs.getString("subject")); r.setMarks(rs.getInt("marks")); r.setTotalMarks(rs.getInt("total_marks")); r.setPercentage(rs.getDouble("percentage")); results.add(r); } }
        } catch (SQLException e) { e.printStackTrace(); }
        return results;
    }
}
