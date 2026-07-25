package dao;

import database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import model.Leaderboard;

public class LeaderboardDAO {
    public ArrayList<Leaderboard> getLeaderboard() {
        ArrayList<Leaderboard> list = new ArrayList<>();
        String sql = "SELECT student_name, SUM(marks) total_score FROM quiz_results GROUP BY student_name ORDER BY total_score DESC, student_name ASC";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            int rank = 1; while (rs.next()) { Leaderboard row = new Leaderboard(); row.setRank(rank++); row.setStudentName(rs.getString("student_name")); row.setTotalScore(rs.getInt("total_score")); list.add(row); }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
