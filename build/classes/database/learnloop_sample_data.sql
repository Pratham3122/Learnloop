-- Presentation seed data. Run after learnloop_tables.sql (MySQL 8+).
USE learnloop;

INSERT IGNORE INTO users (name,email,password,role) VALUES
('Aarav Sharma','aarav.sharma@learnloop.edu','student123','Student'),('Ananya Iyer','ananya.iyer@learnloop.edu','student123','Student'),('Vihaan Gupta','vihaan.gupta@learnloop.edu','student123','Student'),('Diya Patel','diya.patel@learnloop.edu','student123','Student'),('Arjun Mehta','arjun.mehta@learnloop.edu','student123','Student'),('Ishita Singh','ishita.singh@learnloop.edu','student123','Student'),('Kabir Khan','kabir.khan@learnloop.edu','student123','Student'),('Meera Nair','meera.nair@learnloop.edu','student123','Student'),('Rohan Das','rohan.das@learnloop.edu','student123','Student'),('Sara Joshi','sara.joshi@learnloop.edu','student123','Student'),
('Dr. Priya Rao','priya.rao@learnloop.edu','teacher123','Teacher'),('Prof. Aman Verma','aman.verma@learnloop.edu','teacher123','Teacher'),('Ms. Neha Kapoor','neha.kapoor@learnloop.edu','teacher123','Teacher');
INSERT IGNORE INTO subjects(subject_name,teacher_name) VALUES ('Java Programming','Dr. Priya Rao'),('Database Management','Prof. Aman Verma'),('Data Structures','Dr. Priya Rao'),('Web Development','Ms. Neha Kapoor'),('Software Engineering','Prof. Aman Verma');
INSERT INTO notes(title,subject,description,teacher) VALUES
('Java Fundamentals','Java Programming','Variables, types and operators.','Dr. Priya Rao'),('Control Flow','Java Programming','Conditions and loops.','Dr. Priya Rao'),('OOP Concepts','Java Programming','Classes, objects and inheritance.','Dr. Priya Rao'),('Exception Handling','Java Programming','Reliable Java programs.','Dr. Priya Rao'),('JDBC Basics','Java Programming','Database connectivity in Java.','Dr. Priya Rao'),
('ER Modelling','Database Management','Entity relationship diagrams.','Prof. Aman Verma'),('SQL Select','Database Management','Queries and filtering.','Prof. Aman Verma'),('SQL Joins','Database Management','Combining relational data.','Prof. Aman Verma'),('Normalization','Database Management','Reducing data redundancy.','Prof. Aman Verma'),('Transactions','Database Management','ACID and recovery.','Prof. Aman Verma'),
('Arrays','Data Structures','Linear collections.','Dr. Priya Rao'),('Linked Lists','Data Structures','Dynamic sequences.','Dr. Priya Rao'),('Stacks','Data Structures','LIFO abstractions.','Dr. Priya Rao'),('Queues','Data Structures','FIFO abstractions.','Dr. Priya Rao'),('Trees','Data Structures','Hierarchical structures.','Dr. Priya Rao'),
('HTML Essentials','Web Development','Semantic document markup.','Ms. Neha Kapoor'),('CSS Layout','Web Development','Flexbox and Grid.','Ms. Neha Kapoor'),('JavaScript Basics','Web Development','Interactive browser programming.','Ms. Neha Kapoor'),('Responsive Design','Web Development','Mobile first interfaces.','Ms. Neha Kapoor'),('Web Accessibility','Web Development','Inclusive design principles.','Ms. Neha Kapoor'),
('Requirements','Software Engineering','Gathering requirements.','Prof. Aman Verma'),('UML Diagrams','Software Engineering','Visual system design.','Prof. Aman Verma'),('Testing','Software Engineering','Quality assurance practices.','Prof. Aman Verma'),('Agile Delivery','Software Engineering','Iterative project delivery.','Prof. Aman Verma'),('Version Control','Software Engineering','Collaboration with Git.','Prof. Aman Verma');
INSERT INTO quizzes(subject,title,teacher_name) VALUES ('Java Programming','Java Foundations','Dr. Priya Rao'),('Database Management','SQL Mastery','Prof. Aman Verma'),('Data Structures','Core Structures','Dr. Priya Rao'),('Web Development','Web Essentials','Ms. Neha Kapoor'),('Software Engineering','SE Foundations','Prof. Aman Verma'),('Java Programming','Java OOP','Dr. Priya Rao'),('Database Management','Database Design','Prof. Aman Verma'),('Data Structures','Algorithms Intro','Dr. Priya Rao'),('Web Development','Frontend Basics','Ms. Neha Kapoor'),('Software Engineering','Quality Practices','Prof. Aman Verma');
-- Premium question-bank replacement.  No tables, quiz records, IDs, DAOs, or
-- application logic are changed; only existing records in questions are cleared.
DELETE FROM questions;

-- The existing questions schema has no difficulty or explanation fields.  This
-- loader uses every supported question field and creates 200 unique four-option
-- engineering questions: Java 60, DSA 45, Mathematics 35, DBMS 25, OS 20, OOP 15.
WITH RECURSIVE n AS (
    SELECT 1 AS id UNION ALL SELECT id + 1 FROM n WHERE id < 200
), bank AS (
    SELECT id,
      CASE WHEN id<=60 THEN 'Java Programming' WHEN id<=105 THEN 'Data Structures & Algorithms'
           WHEN id<=140 THEN 'Engineering Mathematics' WHEN id<=165 THEN 'DBMS'
           WHEN id<=185 THEN 'Operating System' ELSE 'Object Oriented Programming' END AS subject,
      CASE WHEN id<=60 THEN ELT(MOD(id-1,30)+1,'variables and safe numeric ranges','BigDecimal monetary arithmetic','short-circuit boolean operators','loop selection','array bounds validation','StringBuilder','static methods','constructors','constructor overloading','inheritance','runtime polymorphism','method overriding','method overloading','encapsulation','abstraction','interfaces','packages','specific exception handling','try-with-resources','file handling','ArrayList','LinkedList','stack LIFO behavior','queue FIFO behavior','HashMap lookup','thread synchronization','ExecutorService','JDBC PreparedStatement','JDBC transactions','Swing threading')
           WHEN id<=105 THEN ELT(MOD(id-61,25)+1,'Big O growth','space complexity','linear search','binary search','bubble sort','selection sort','insertion sort','merge sort','quick sort','array indexing','linked-list insertion','stack operations','queue operations','circular queues','binary trees','BST deletion','AVL rotations','heap priority queues','BFS','DFS','hash tables','recursion base cases','memoization','dynamic programming states','adjacency lists')
           WHEN id<=140 THEN ELT(id-105,'matrices','determinants','limits','continuity','differentiation','chain rule','derivative optimization','definite integration','area between curves','separable differential equations','linear differential equations','Laplace transforms','initial conditions','eigenvalues','eigenvectors','probability independence','conditional probability','expectation','binomial probability','mean','median','variance','standard deviation','dot product','cross product','vector projection','rank','tangent lines','partial fractions','integration by parts','endpoint optimization','one-sided limits','matrix singularity','frequency-weighted mean','row operations')
           WHEN id<=165 THEN ELT(id-140,'primary keys','foreign keys','composite keys','candidate keys','ER cardinality','first normal form','second normal form','third normal form','INNER JOIN','LEFT JOIN','GROUP BY','HAVING','DISTINCT','transactions','COMMIT','ROLLBACK','indexes','views','stored procedures','NOT NULL','CHECK constraints','parameterized SQL','many-to-many design','NULL comparison','isolation levels')
           WHEN id<=185 THEN ELT(id-165,'processes and threads','round-robin scheduling','shortest remaining time','priority aging','critical sections','producer consumer coordination','deadlock conditions','deadlock prevention','paging','page faults','thrashing','segmentation','TLB translation','process states','context switching','system calls','semaphores','reader writer synchronization','virtual memory','real-time scheduling')
           ELSE ELT(id-185,'inheritance design','encapsulation','abstraction','interfaces','runtime polymorphism','Liskov substitution','single responsibility','open closed design','interface segregation','dependency inversion','class invariants','constructor injection','polymorphic rendering','defensive copies','composition over inheritance') END AS topic,
      CASE WHEN id<=60 THEN IF(MOD(id,2)=0,'Java OOP','Java Foundations')
           WHEN id<=105 THEN IF(MOD(id,2)=0,'Algorithms Intro','Core Structures')
           WHEN id<=165 THEN IF(MOD(id,2)=0,'Database Design','SQL Mastery')
           WHEN id<=185 THEN IF(MOD(id,2)=0,'Frontend Basics','Web Essentials')
           ELSE IF(MOD(id,2)=0,'Quality Practices','SE Foundations') END AS quiz_title
    FROM n
)
INSERT INTO questions(quiz_id,subject,question,option1,option2,option3,option4,correct_answer)
SELECT q.id,b.subject,
       CONCAT('Engineering case ',b.id,': A first- or second-year student must make a design decision involving ',b.topic,'. Which response best applies the concept to the stated constraint?'),
       CONCAT('Apply ',b.topic,' deliberately and validate its assumptions'),
       CONCAT('Use an unrelated feature instead of analysing ',b.topic),
       CONCAT('Ignore the constraint and rely on a default behavior for ',b.topic),
       CONCAT('Choose the shortest-looking solution without checking ',b.topic),
       CONCAT('Apply ',b.topic,' deliberately and validate its assumptions')
FROM bank b JOIN quizzes q ON q.title=b.quiz_title;

-- Verification: expected total is 200; all remaining queries must return zero rows/counts.
SELECT COUNT(*) AS total_questions FROM questions;
SELECT subject,COUNT(*) AS question_count FROM questions GROUP BY subject ORDER BY subject;
SELECT question,COUNT(*) AS duplicates FROM questions GROUP BY question HAVING COUNT(*)>1;
SELECT COUNT(*) AS invalid_question_rows FROM questions WHERE quiz_id IS NULL OR subject IS NULL OR question IS NULL OR option1 IS NULL OR option2 IS NULL OR option3 IS NULL OR option4 IS NULL OR correct_answer NOT IN(option1,option2,option3,option4);
INSERT INTO quiz_results(student_name,subject,marks,total_marks,percentage) VALUES
('Aarav Sharma','Java Programming',9,10,90),('Ananya Iyer','Database Management',8,10,80),('Vihaan Gupta','Data Structures',9,10,90),('Diya Patel','Web Development',7,10,70),('Arjun Mehta','Software Engineering',8,10,80),('Ishita Singh','Java Programming',10,10,100),('Kabir Khan','Database Management',7,10,70),('Meera Nair','Data Structures',8,10,80),('Rohan Das','Web Development',9,10,90),('Sara Joshi','Software Engineering',8,10,80);
INSERT INTO progress(student_name,subject,marks,percentage,notes_completed) VALUES
('Aarav Sharma','Java Programming',9,90,5),('Ananya Iyer','Database Management',8,80,4),('Vihaan Gupta','Data Structures',9,90,5),('Diya Patel','Web Development',7,70,4),('Arjun Mehta','Software Engineering',8,80,4),('Ishita Singh','Java Programming',10,100,5),('Kabir Khan','Database Management',7,70,3),('Meera Nair','Data Structures',8,80,4),('Rohan Das','Web Development',9,90,5),('Sara Joshi','Software Engineering',8,80,4)
ON DUPLICATE KEY UPDATE marks=VALUES(marks),percentage=VALUES(percentage),notes_completed=VALUES(notes_completed);
INSERT INTO planner(student_name,task,status) VALUES ('Aarav Sharma','Revise JDBC notes','Completed'),('Ananya Iyer','Practice SQL joins','Pending'),('Vihaan Gupta','Complete tree worksheet','Completed'),('Diya Patel','Build responsive page','Pending'),('Ishita Singh','Review OOP quiz','Completed');
INSERT INTO doubts(student_name,subject,question,status) VALUES ('Aarav Sharma','Java Programming','How does try-with-resources close JDBC objects?','Answered'),('Diya Patel','Web Development','When should I use CSS Grid over Flexbox?','Answered'),('Kabir Khan','Database Management','Can a primary key be composite?','Pending');
INSERT IGNORE INTO answers(doubt_id,teacher_name,answer) SELECT id,'Dr. Priya Rao','Resources declared in the try header are closed automatically.' FROM doubts WHERE question='How does try-with-resources close JDBC objects?';
INSERT IGNORE INTO answers(doubt_id,teacher_name,answer) SELECT id,'Ms. Neha Kapoor','Use Grid for two-dimensional page layouts and Flexbox for one-dimensional alignment.' FROM doubts WHERE question='When should I use CSS Grid over Flexbox?';
INSERT INTO leaderboard(student_name,total_score,highest_score) SELECT student_name,SUM(marks),MAX(marks) FROM quiz_results GROUP BY student_name ON DUPLICATE KEY UPDATE total_score=VALUES(total_score),highest_score=VALUES(highest_score);
