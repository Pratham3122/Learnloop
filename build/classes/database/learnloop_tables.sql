-- LearnLoop schema. Run in MySQL 8+ before starting the application.
CREATE DATABASE IF NOT EXISTS learnloop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE learnloop;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE, password VARCHAR(255) NOT NULL,
  role ENUM('Student','Teacher','Admin') NOT NULL, INDEX idx_users_role (role)
);
CREATE TABLE IF NOT EXISTS subjects (
  id INT AUTO_INCREMENT PRIMARY KEY, subject_name VARCHAR(100) NOT NULL UNIQUE,
  teacher_name VARCHAR(100) NOT NULL, INDEX idx_subject_teacher (teacher_name)
);
CREATE TABLE IF NOT EXISTS notes (
  id INT AUTO_INCREMENT PRIMARY KEY, title VARCHAR(100) NOT NULL, subject VARCHAR(100) NOT NULL,
  description TEXT NOT NULL, teacher VARCHAR(100) NOT NULL, INDEX idx_notes_subject (subject)
);
CREATE TABLE IF NOT EXISTS planner (
  id INT AUTO_INCREMENT PRIMARY KEY, student_name VARCHAR(100) NOT NULL, task VARCHAR(255) NOT NULL,
  status ENUM('Pending','Completed') NOT NULL DEFAULT 'Pending', INDEX idx_planner_student (student_name)
);
CREATE TABLE IF NOT EXISTS doubts (
  id INT AUTO_INCREMENT PRIMARY KEY, student_name VARCHAR(100) NOT NULL, subject VARCHAR(100) NOT NULL,
  question TEXT NOT NULL, status ENUM('Pending','Answered') NOT NULL DEFAULT 'Pending', created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_doubts_student_status (student_name,status)
);
CREATE TABLE IF NOT EXISTS answers (
  id INT AUTO_INCREMENT PRIMARY KEY, doubt_id INT NOT NULL, teacher_name VARCHAR(100), answer TEXT NOT NULL,
  answered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, UNIQUE KEY uq_answer_doubt (doubt_id),
  CONSTRAINT fk_answers_doubt FOREIGN KEY (doubt_id) REFERENCES doubts(id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS quizzes (
  id INT AUTO_INCREMENT PRIMARY KEY, subject VARCHAR(100) NOT NULL, title VARCHAR(150) NOT NULL,
  teacher_name VARCHAR(100), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, INDEX idx_quizzes_subject (subject)
);
CREATE TABLE IF NOT EXISTS questions (
  id INT AUTO_INCREMENT PRIMARY KEY, quiz_id INT NULL, subject VARCHAR(100) NOT NULL, question TEXT NOT NULL,
  option1 VARCHAR(200) NOT NULL, option2 VARCHAR(200) NOT NULL, option3 VARCHAR(200) NOT NULL, option4 VARCHAR(200) NOT NULL,
  correct_answer VARCHAR(200) NOT NULL, INDEX idx_questions_subject (subject),
  CONSTRAINT fk_questions_quiz FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE SET NULL
);
CREATE TABLE IF NOT EXISTS quiz_results (
  id INT AUTO_INCREMENT PRIMARY KEY, student_name VARCHAR(100) NOT NULL, subject VARCHAR(100) NOT NULL,
  marks INT NOT NULL CHECK (marks >= 0), total_marks INT NOT NULL CHECK (total_marks > 0), percentage DECIMAL(5,2) NOT NULL,
  attempted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, INDEX idx_results_student (student_name), INDEX idx_results_score (marks)
);
CREATE TABLE IF NOT EXISTS progress (
  id INT AUTO_INCREMENT PRIMARY KEY, student_name VARCHAR(100) NOT NULL, subject VARCHAR(100) NOT NULL,
  marks INT NOT NULL DEFAULT 0, percentage DECIMAL(5,2) NOT NULL DEFAULT 0, notes_completed INT NOT NULL DEFAULT 0,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, UNIQUE KEY uq_progress_student_subject (student_name,subject)
);
CREATE TABLE IF NOT EXISTS leaderboard (
  student_name VARCHAR(100) PRIMARY KEY, total_score INT NOT NULL DEFAULT 0, highest_score INT NOT NULL DEFAULT 0,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Compatibility audit records retained by the existing answer screen/API.
CREATE TABLE IF NOT EXISTS quiz_answers (
  id INT AUTO_INCREMENT PRIMARY KEY, student_name VARCHAR(100) NOT NULL, question_id INT NOT NULL,
  selected_answer VARCHAR(200) NOT NULL, marks INT NOT NULL DEFAULT 0, INDEX idx_quiz_answers_student (student_name),
  CONSTRAINT fk_quiz_answers_question FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);
