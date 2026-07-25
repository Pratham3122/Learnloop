package gui;

import dao.AnswerDAO;
import dao.ProgressDAO;
import dao.QuizDAO;
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Question;

/**
 *
 * @author Pratham
 */
public class QuizFrame extends javax.swing.JFrame {

    private String studentName;
    private ArrayList<Question> questions;
    private int currentIndex = 0;
    private int score = 0;

    public QuizFrame() {
        initComponents();
        loadSubjects();
    }

    public QuizFrame(String studentName) {
        this.studentName = studentName;
        initComponents();
        loadSubjects();
    }

    private void loadSubjects() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT DISTINCT subject FROM questions";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            cmbSubject.removeAllItems();
            while (rs.next()) {
                cmbSubject.addItem(rs.getString("subject"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void displayQuestion() {
        if (questions != null && currentIndex < questions.size()) {
            Question q = questions.get(currentIndex);
            lblQuestion.setText((currentIndex + 1) + ". " + q.getQuestion());
            radioOption1.setText(q.getOption1());
            radioOption2.setText(q.getOption2());
            radioOption3.setText(q.getOption3());
            radioOption4.setText(q.getOption4());
            btnGroup.clearSelection();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGroup = new javax.swing.ButtonGroup();
        mainPanel = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        lblTitle = new javax.swing.JLabel();
        lblScore = new javax.swing.JLabel();
        subjectPanel = new javax.swing.JPanel();
        lblSubject = new javax.swing.JLabel();
        cmbSubject = new javax.swing.JComboBox<String>();
        btnStart = new javax.swing.JButton();
        quizPanel = new javax.swing.JPanel();
        lblQuestion = new javax.swing.JLabel();
        radioOption1 = new javax.swing.JRadioButton();
        radioOption2 = new javax.swing.JRadioButton();
        radioOption3 = new javax.swing.JRadioButton();
        radioOption4 = new javax.swing.JRadioButton();
        btnNext = new javax.swing.JButton();
        btnSubmit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(900, 750));

        mainPanel.setBackground(new java.awt.Color(245, 247, 250));

        btnBack.setBackground(new java.awt.Color(104, 81, 70));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("< Back");
        btnBack.setBorderPainted(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(17, 24, 39));
        lblTitle.setText("Take Quiz");

        lblScore.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblScore.setForeground(new java.awt.Color(16, 101, 168));
        lblScore.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblScore.setText("Score: 0");

        subjectPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblSubject.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSubject.setForeground(new java.awt.Color(39, 55, 71));
        lblSubject.setText("Select Subject:");

        cmbSubject.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N

        btnStart.setBackground(new java.awt.Color(16, 168, 101));
        btnStart.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnStart.setForeground(new java.awt.Color(255, 255, 255));
        btnStart.setText("Start Quiz");
        btnStart.setBorderPainted(false);
        btnStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStartActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout subjectPanelLayout = new javax.swing.GroupLayout(subjectPanel);
        subjectPanel.setLayout(subjectPanelLayout);
        subjectPanelLayout.setHorizontalGroup(
            subjectPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(subjectPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblSubject)
                .addGap(20, 20, 20)
                .addComponent(cmbSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnStart, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );
        subjectPanelLayout.setVerticalGroup(
            subjectPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(subjectPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(subjectPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSubject)
                    .addComponent(cmbSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnStart, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        quizPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblQuestion.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblQuestion.setForeground(new java.awt.Color(17, 24, 39));
        lblQuestion.setText("Question will appear here");

        radioOption1.setBackground(new java.awt.Color(255, 255, 255));
        btnGroup.add(radioOption1);
        radioOption1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        radioOption1.setForeground(new java.awt.Color(39, 55, 71));
        radioOption1.setText("Option 1");

        radioOption2.setBackground(new java.awt.Color(255, 255, 255));
        btnGroup.add(radioOption2);
        radioOption2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        radioOption2.setForeground(new java.awt.Color(39, 55, 71));
        radioOption2.setText("Option 2");

        radioOption3.setBackground(new java.awt.Color(255, 255, 255));
        btnGroup.add(radioOption3);
        radioOption3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        radioOption3.setForeground(new java.awt.Color(39, 55, 71));
        radioOption3.setText("Option 3");

        radioOption4.setBackground(new java.awt.Color(255, 255, 255));
        btnGroup.add(radioOption4);
        radioOption4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        radioOption4.setForeground(new java.awt.Color(39, 55, 71));
        radioOption4.setText("Option 4");

        btnNext.setBackground(new java.awt.Color(37, 99, 235));
        btnNext.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnNext.setForeground(new java.awt.Color(255, 255, 255));
        btnNext.setText("Next");
        btnNext.setBorderPainted(false);
        btnNext.setEnabled(false);
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });

        btnSubmit.setBackground(new java.awt.Color(16, 168, 101));
        btnSubmit.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnSubmit.setForeground(new java.awt.Color(255, 255, 255));
        btnSubmit.setText("Submit");
        btnSubmit.setBorderPainted(false);
        btnSubmit.setEnabled(false);
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout quizPanelLayout = new javax.swing.GroupLayout(quizPanel);
        quizPanel.setLayout(quizPanelLayout);
        quizPanelLayout.setHorizontalGroup(
            quizPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(quizPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(quizPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblQuestion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(radioOption1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(radioOption2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(radioOption3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(radioOption4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(quizPanelLayout.createSequentialGroup()
                        .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(btnSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40))
        );
        quizPanelLayout.setVerticalGroup(
            quizPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(quizPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(lblQuestion)
                .addGap(30, 30, 30)
                .addComponent(radioOption1)
                .addGap(15, 15, 15)
                .addComponent(radioOption2)
                .addGap(15, 15, 15)
                .addComponent(radioOption3)
                .addGap(15, 15, 15)
                .addComponent(radioOption4)
                .addGap(40, 40, 40)
                .addGroup(quizPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(btnBack)
                        .addGap(20, 20, 20)
                        .addComponent(lblTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 150, Short.MAX_VALUE)
                        .addComponent(lblScore, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(subjectPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(quizPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(50, 50, 50))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitle)
                    .addComponent(lblScore, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(subjectPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(quizPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(50, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStartActionPerformed
        if (cmbSubject.getSelectedItem() == null) return;
        String subject = cmbSubject.getSelectedItem().toString();
        QuizDAO dao = new QuizDAO();
        questions = dao.getQuestionsBySubject(subject);
        if (questions == null || questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions available for this subject.");
            return;
        }
        currentIndex = 0;
        score = 0;
        lblScore.setText("Score: " + score);
        displayQuestion();
        btnNext.setEnabled(true);
        btnSubmit.setEnabled(false);
        cmbSubject.setEnabled(false);
        btnStart.setEnabled(false);
    }//GEN-LAST:event_btnStartActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        if (!radioOption1.isSelected() && !radioOption2.isSelected() && !radioOption3.isSelected() && !radioOption4.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select an answer.");
            return;
        }

        String selectedAnswer = "";
        if (radioOption1.isSelected()) selectedAnswer = radioOption1.getText();
        else if (radioOption2.isSelected()) selectedAnswer = radioOption2.getText();
        else if (radioOption3.isSelected()) selectedAnswer = radioOption3.getText();
        else if (radioOption4.isSelected()) selectedAnswer = radioOption4.getText();

        Question q = questions.get(currentIndex);
        boolean isCorrect = selectedAnswer.equals(q.getCorrectAnswer());
        if (isCorrect) {
            score++;
            lblScore.setText("Score: " + score);
        }

        // Save answer logic
        AnswerDAO ansDao = new AnswerDAO();
        ansDao.saveAnswer(studentName, q.getId(), selectedAnswer, isCorrect ? 1 : 0);

        currentIndex++;
        if (currentIndex < questions.size()) {
            displayQuestion();
            if (currentIndex == questions.size() - 1) {
                btnNext.setEnabled(false);
                btnSubmit.setEnabled(true);
            }
        }
    }//GEN-LAST:event_btnNextActionPerformed

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        if (!radioOption1.isSelected() && !radioOption2.isSelected() && !radioOption3.isSelected() && !radioOption4.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select an answer.");
            return;
        }

        String selectedAnswer = "";
        if (radioOption1.isSelected()) selectedAnswer = radioOption1.getText();
        else if (radioOption2.isSelected()) selectedAnswer = radioOption2.getText();
        else if (radioOption3.isSelected()) selectedAnswer = radioOption3.getText();
        else if (radioOption4.isSelected()) selectedAnswer = radioOption4.getText();

        Question q = questions.get(currentIndex);
        boolean isCorrect = selectedAnswer.equals(q.getCorrectAnswer());
        if (isCorrect) {
            score++;
            lblScore.setText("Score: " + score);
        }

        AnswerDAO ansDao = new AnswerDAO();
        ansDao.saveAnswer(studentName, q.getId(), selectedAnswer, isCorrect ? 1 : 0);

        double percentage = ((double) score / questions.size()) * 100;
        ProgressDAO progDao = new ProgressDAO();
        progDao.saveProgress(studentName, q.getSubject(), score, percentage);
        dao.ResultDAO resultDao = new dao.ResultDAO();
        resultDao.saveResult(studentName, q.getSubject(), score, questions.size(), percentage);

        JOptionPane.showMessageDialog(this, "Quiz completed! Your score is: " + score + "/" + questions.size() + "\nPercentage: " + percentage + "%");
        btnSubmit.setEnabled(false);
    }//GEN-LAST:event_btnSubmitActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(QuizFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new QuizFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.ButtonGroup btnGroup;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnStart;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JComboBox<String> cmbSubject;
    private javax.swing.JLabel lblQuestion;
    private javax.swing.JLabel lblScore;
    private javax.swing.JLabel lblSubject;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel quizPanel;
    private javax.swing.JRadioButton radioOption1;
    private javax.swing.JRadioButton radioOption2;
    private javax.swing.JRadioButton radioOption3;
    private javax.swing.JRadioButton radioOption4;
    private javax.swing.JPanel subjectPanel;
    // End of variables declaration//GEN-END:variables
}
