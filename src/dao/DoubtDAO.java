package dao;

import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import model.Doubt;

public class DoubtDAO {
    public boolean addDoubt(String studentName, String subject, String question) {
        String sql = "INSERT INTO doubts(student_name,subject,question,status) VALUES(?,?,?,'Pending')";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) return false;
            ps.setString(1, studentName); ps.setString(2, subject); ps.setString(3, question);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    public boolean answerDoubt(int id, String answer) {
        String insert = "INSERT INTO answers(doubt_id,answer) VALUES(?,?) ON DUPLICATE KEY UPDATE answer=VALUES(answer), answered_at=CURRENT_TIMESTAMP";
        String update = "UPDATE doubts SET status='Answered' WHERE id=?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return false;
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(insert); PreparedStatement us = con.prepareStatement(update)) {
                ps.setInt(1,id); ps.setString(2,answer); ps.executeUpdate(); us.setInt(1,id); boolean changed = us.executeUpdate() == 1; con.commit(); return changed;
            } catch (SQLException e) { con.rollback(); throw e; }
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    public ArrayList<Doubt> getAllDoubts() { return getDoubts(null); }
    public ArrayList<Doubt> getDoubtsByStudent(String studentName) { return getDoubts(studentName); }
    private ArrayList<Doubt> getDoubts(String studentName) {
        ArrayList<Doubt> list = new ArrayList<>();
        String sql = "SELECT d.id,d.student_name,d.subject,d.question,a.answer FROM doubts d LEFT JOIN answers a ON a.doubt_id=d.id" + (studentName == null ? " ORDER BY d.id DESC" : " WHERE d.student_name=? ORDER BY d.id DESC");
        try (Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            if (con == null) return list;
            if (studentName != null) ps.setString(1,studentName);
            try(ResultSet rs=ps.executeQuery()) { while(rs.next()) { Doubt d=new Doubt(); d.setId(rs.getInt("id")); d.setStudentName(rs.getString("student_name")); d.setSubject(rs.getString("subject")); d.setQuestion(rs.getString("question")); d.setAnswer(rs.getString("answer")); list.add(d); } }
        } catch(SQLException e) { e.printStackTrace(); }
        return list;
    }
}
