package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Note;

public class NoteDAO {

    Connection con;
    

    public NoteDAO() {
        con = DBConnection.getConnection();
    }

    // Upload Note
    public boolean uploadNote(String title,
                              String subject,
                              String description,
                              String teacher) {

        try {

            String sql = "INSERT INTO notes(title,subject,description,teacher) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, subject);
            ps.setString(3, description);
            ps.setString(4, teacher);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // View All Notes
    public ArrayList<Note> getAllNotes() {

        ArrayList<Note> noteList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM notes";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Note note = new Note();

                note.setId(rs.getInt("id"));
                note.setTitle(rs.getString("title"));
                note.setSubject(rs.getString("subject"));
                note.setDescription(rs.getString("description"));
                note.setTeacher(rs.getString("teacher"));

                noteList.add(note);

            }
            

        } catch (Exception e) {

            e.printStackTrace();

        }

        return noteList;
    }
public boolean updateNote(int id,
                          String title,
                          String subject,
                          String description,
                          String teacher) {

    try {

        String sql = "UPDATE notes SET title=?, subject=?, description=?, teacher=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, title);
        ps.setString(2, subject);
        ps.setString(3, description);
        ps.setString(4, teacher);
        ps.setInt(5, id);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        e.printStackTrace();
        return false;

    }

}
public boolean deleteNote(int id) {

    try {

        String sql = "DELETE FROM notes WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        e.printStackTrace();

        return false;

    }

}
public ArrayList<Note> searchNotes(String keyword) {

    ArrayList<Note> noteList = new ArrayList<>();

    try {

        String sql = "SELECT * FROM notes WHERE title LIKE ? OR subject LIKE ? OR teacher LIKE ?";

        PreparedStatement ps = con.prepareStatement(sql);

        String search = "%" + keyword + "%";

        ps.setString(1, search);
        ps.setString(2, search);
        ps.setString(3, search);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Note note = new Note();

            note.setId(rs.getInt("id"));
            note.setTitle(rs.getString("title"));
            note.setSubject(rs.getString("subject"));
            note.setDescription(rs.getString("description"));
            note.setTeacher(rs.getString("teacher"));

            noteList.add(note);

        }

    } catch (Exception e) {

        e.printStackTrace();

    }

    return noteList;

}
}
