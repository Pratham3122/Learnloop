    package model;
    import java.sql.ResultSet;
import java.util.ArrayList;
import model.Note;

    public class Note {

        private int id;
        private String title;
        private String subject;
        private String description;
        private String teacher;

        public Note() {
        }

        public Note(int id, String title, String subject, String description, String teacher) {
            this.id = id;
            this.title = title;
            this.subject = subject;
            this.description = description;
            this.teacher = teacher;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getSubject() {
            return subject;
        }

        public void setSubject(String subject) {
            this.subject = subject;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getTeacher() {
            return teacher;
        }

        public void setTeacher(String teacher) {
            this.teacher = teacher;
        }

    }