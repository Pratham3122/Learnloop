package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Progress;

public class ProgressDAO {

    Connection con;

    public ProgressDAO() {

        con = DBConnection.getConnection();

    }

    // Save Progress
    public boolean saveProgress(String studentName, String subject, int marks, double percentage) {

        try {

            String sql = "INSERT INTO progress(student_name, subject, marks, percentage) VALUES(?,?,?,?) ON DUPLICATE KEY UPDATE marks=VALUES(marks), percentage=VALUES(percentage)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, studentName);
            ps.setString(2, subject);
            ps.setInt(3, marks);
            ps.setDouble(4, percentage);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Update Progress
    public boolean updateProgress(int id, int marks, double percentage) {

        try {

            String sql = "UPDATE progress SET marks=?, percentage=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, marks);
            ps.setDouble(2, percentage);
            ps.setInt(3, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Get Progress By Student
    public ArrayList<Progress> getProgressByStudent(String studentName) {

        ArrayList<Progress> progressList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM progress WHERE student_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, studentName);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Progress progress = new Progress();

                progress.setId(rs.getInt("id"));
                progress.setStudentName(rs.getString("student_name"));
                progress.setSubject(rs.getString("subject"));
                progress.setMarks(rs.getInt("marks"));
                progress.setPercentage(rs.getDouble("percentage"));
                progress.setNotesCompleted(rs.getInt("notes_completed"));

                progressList.add(progress);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return progressList;

    }

    // Get All Progress
    public ArrayList<Progress> getAllProgress() {

        ArrayList<Progress> progressList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM progress";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Progress progress = new Progress();

                progress.setId(rs.getInt("id"));
                progress.setStudentName(rs.getString("student_name"));
                progress.setSubject(rs.getString("subject"));
                progress.setMarks(rs.getInt("marks"));
                progress.setPercentage(rs.getDouble("percentage"));
                progress.setNotesCompleted(rs.getInt("notes_completed"));

                progressList.add(progress);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return progressList;

    }

    // Get Leaderboard (sorted by total marks)
    public ArrayList<Object[]> getLeaderboard() {

        ArrayList<Object[]> leaderboard = new ArrayList<>();

        try {

            String sql = "SELECT student_name, SUM(marks) as total_marks FROM quiz_results GROUP BY student_name ORDER BY total_marks DESC, student_name ASC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            int rank = 1;

            while (rs.next()) {

                Object[] row = new Object[]{
                    rank++,
                    rs.getString("student_name"),
                    rs.getInt("total_marks")
                };

                leaderboard.add(row);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return leaderboard;

    }

}
