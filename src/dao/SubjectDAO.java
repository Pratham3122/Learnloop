package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Subject;

public class SubjectDAO {

    Connection con;

    public SubjectDAO() {
        con = DBConnection.getConnection();
    }

    // Add Subject
    public boolean addSubject(String subjectName, String teacherName) {

        try {

            String sql = "INSERT INTO subjects(subject_name, teacher_name) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subjectName);
            ps.setString(2, teacherName);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Update Subject
    public boolean updateSubject(int id, String subjectName, String teacherName) {

        try {

            String sql = "UPDATE subjects SET subject_name=?, teacher_name=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subjectName);
            ps.setString(2, teacherName);
            ps.setInt(3, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Delete Subject
    public boolean deleteSubject(int id) {

        try {

            String sql = "DELETE FROM subjects WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Search Subject
    public ArrayList<Subject> searchSubject(String keyword) {

        ArrayList<Subject> subjectList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM subjects WHERE subject_name LIKE ? OR teacher_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Subject subject = new Subject();

                subject.setSubjectId(rs.getInt("id"));
                subject.setSubjectName(rs.getString("subject_name"));
                subject.setTeacherName(rs.getString("teacher_name"));

                subjectList.add(subject);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return subjectList;

    }

    // Get All Subjects
    public ArrayList<Subject> getAllSubjects() {

        ArrayList<Subject> subjectList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM subjects";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Subject subject = new Subject();

                subject.setSubjectId(rs.getInt("id"));
                subject.setSubjectName(rs.getString("subject_name"));
                subject.setTeacherName(rs.getString("teacher_name"));

                subjectList.add(subject);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return subjectList;

    }

}
