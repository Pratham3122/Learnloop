package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Creates the runtime schema used by the Swing application. The complete deployable schema is learnloop_tables.sql. */
public final class DatabaseInitializer {
    private DatabaseInitializer() { }
    public static void initializeDatabase() {
        try { Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection root = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "root"); Statement st = root.createStatement()) { st.executeUpdate("CREATE DATABASE IF NOT EXISTS learnloop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci"); }
            try (Connection con = DBConnection.getConnection(); Statement st = con == null ? null : con.createStatement()) {
                if (st == null) return;
                st.executeUpdate("CREATE TABLE IF NOT EXISTS users(id INT AUTO_INCREMENT PRIMARY KEY,name VARCHAR(100) NOT NULL,email VARCHAR(100) NOT NULL UNIQUE,password VARCHAR(255) NOT NULL,role VARCHAR(20) NOT NULL)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS subjects(id INT AUTO_INCREMENT PRIMARY KEY,subject_name VARCHAR(100) NOT NULL UNIQUE,teacher_name VARCHAR(100) NOT NULL)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS notes(id INT AUTO_INCREMENT PRIMARY KEY,title VARCHAR(100) NOT NULL,subject VARCHAR(100) NOT NULL,description TEXT NOT NULL,teacher VARCHAR(100) NOT NULL)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS planner(id INT AUTO_INCREMENT PRIMARY KEY,student_name VARCHAR(100) NOT NULL,task VARCHAR(255) NOT NULL,status VARCHAR(20) NOT NULL DEFAULT 'Pending')");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS doubts(id INT AUTO_INCREMENT PRIMARY KEY,student_name VARCHAR(100) NOT NULL,subject VARCHAR(100) NOT NULL,question TEXT NOT NULL,status VARCHAR(20) NOT NULL DEFAULT 'Pending')");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS answers(id INT AUTO_INCREMENT PRIMARY KEY,doubt_id INT NOT NULL UNIQUE,teacher_name VARCHAR(100),answer TEXT NOT NULL,answered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,FOREIGN KEY(doubt_id) REFERENCES doubts(id) ON DELETE CASCADE)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS quizzes(id INT AUTO_INCREMENT PRIMARY KEY,subject VARCHAR(100) NOT NULL,title VARCHAR(150) NOT NULL,teacher_name VARCHAR(100),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS questions(id INT AUTO_INCREMENT PRIMARY KEY,quiz_id INT NULL,subject VARCHAR(100) NOT NULL,question TEXT NOT NULL,option1 VARCHAR(200) NOT NULL,option2 VARCHAR(200) NOT NULL,option3 VARCHAR(200) NOT NULL,option4 VARCHAR(200) NOT NULL,correct_answer VARCHAR(200) NOT NULL)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS quiz_answers(id INT AUTO_INCREMENT PRIMARY KEY,student_name VARCHAR(100) NOT NULL,question_id INT NOT NULL,selected_answer VARCHAR(200) NOT NULL,marks INT NOT NULL DEFAULT 0)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS quiz_results(id INT AUTO_INCREMENT PRIMARY KEY,student_name VARCHAR(100) NOT NULL,subject VARCHAR(100) NOT NULL,marks INT NOT NULL,total_marks INT NOT NULL,percentage DECIMAL(5,2) NOT NULL,attempted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS progress(id INT AUTO_INCREMENT PRIMARY KEY,student_name VARCHAR(100) NOT NULL,subject VARCHAR(100) NOT NULL,marks INT NOT NULL DEFAULT 0,percentage DECIMAL(5,2) NOT NULL DEFAULT 0,notes_completed INT NOT NULL DEFAULT 0,UNIQUE KEY uq_progress_student_subject(student_name,subject))");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS leaderboard(student_name VARCHAR(100) PRIMARY KEY,total_score INT NOT NULL DEFAULT 0,highest_score INT NOT NULL DEFAULT 0)");
                st.executeUpdate("INSERT IGNORE INTO users(id,name,email,password,role) VALUES(1,'System Admin','admin@learnloop.com','admin123','Admin')");
            }
        } catch (ClassNotFoundException | SQLException ex) { System.err.println("Database initialization failed: " + ex.getMessage()); }
    }
}
