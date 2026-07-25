package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class PlannerDAO {

    Connection con;

    public PlannerDAO() {
        con = DBConnection.getConnection();
    }

    // Add Task
    public boolean addTask(String studentName, String task) {

        try {

            String sql = "INSERT INTO planner(student_name, task, status) VALUES(?,?,'Pending')";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, studentName);
            ps.setString(2, task);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Delete Task
    public boolean deleteTask(int id) {

        try {

            String sql = "DELETE FROM planner WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Get Tasks By Student
    public ArrayList<Object[]> getTasksByStudent(String studentName) {

        ArrayList<Object[]> taskList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM planner WHERE student_name=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, studentName);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Object[] row = new Object[]{
                    rs.getInt("id"),
                    rs.getString("task"),
                    rs.getString("status")
                };

                taskList.add(row);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return taskList;

    }

    // Update Task Status
    public boolean updateTaskStatus(int id, String status) {

        try {

            String sql = "UPDATE planner SET status=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

}
