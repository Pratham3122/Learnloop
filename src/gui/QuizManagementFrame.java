package gui;

import dao.QuizDAO;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Question;

/**
 *
 * @author Pratham
 */
public class QuizManagementFrame extends javax.swing.JFrame {

    public QuizManagementFrame() {
        initComponents();
        loadQuestions();
        txtId.setVisible(false);
    }

    private void loadQuestions() {
        QuizDAO dao = new QuizDAO();
        ArrayList<Question> list = dao.getAllQuestions();
        DefaultTableModel model = (DefaultTableModel) tblQuestions.getModel();
        model.setRowCount(0);
        for (Question q : list) {
            model.addRow(new Object[]{
                q.getId(),
                q.getSubject(),
                q.getQuestion(),
                q.getOption1(),
                q.getOption2(),
                q.getOption3(),
                q.getOption4(),
                q.getCorrectAnswer()
            });
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtSubject.setText("");
        txtQuestion.setText("");
        txtOption1.setText("");
        txtOption2.setText("");
        txtOption3.setText("");
        txtOption4.setText("");
        txtCorrectAnswer.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        lblTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblQuestions = new javax.swing.JTable();
        formPanel = new javax.swing.JPanel();
        lblSubject = new javax.swing.JLabel();
        txtSubject = new javax.swing.JTextField();
        lblQuestion = new javax.swing.JLabel();
        txtQuestion = new javax.swing.JTextField();
        lblCorrectAnswer = new javax.swing.JLabel();
        txtCorrectAnswer = new javax.swing.JTextField();
        lblOption1 = new javax.swing.JLabel();
        txtOption1 = new javax.swing.JTextField();
        lblOption2 = new javax.swing.JLabel();
        txtOption2 = new javax.swing.JTextField();
        lblOption3 = new javax.swing.JLabel();
        txtOption3 = new javax.swing.JTextField();
        lblOption4 = new javax.swing.JLabel();
        txtOption4 = new javax.swing.JTextField();
        txtId = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1100, 800));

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
        lblTitle.setText("Manage Quizzes");

        tblQuestions.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblQuestions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Subject", "Question", "Opt1", "Opt2", "Opt3", "Opt4", "Answer"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblQuestions.setRowHeight(30);
        tblQuestions.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblQuestionsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblQuestions);

        formPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblSubject.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSubject.setForeground(new java.awt.Color(39, 55, 71));
        lblSubject.setText("Subject:");

        txtSubject.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblQuestion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblQuestion.setForeground(new java.awt.Color(39, 55, 71));
        lblQuestion.setText("Question:");

        txtQuestion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblCorrectAnswer.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCorrectAnswer.setForeground(new java.awt.Color(39, 55, 71));
        lblCorrectAnswer.setText("Answer:");

        txtCorrectAnswer.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblOption1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblOption1.setForeground(new java.awt.Color(39, 55, 71));
        lblOption1.setText("Option 1:");

        txtOption1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblOption2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblOption2.setForeground(new java.awt.Color(39, 55, 71));
        lblOption2.setText("Option 2:");

        txtOption2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblOption3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblOption3.setForeground(new java.awt.Color(39, 55, 71));
        lblOption3.setText("Option 3:");

        txtOption3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblOption4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblOption4.setForeground(new java.awt.Color(39, 55, 71));
        lblOption4.setText("Option 4:");

        txtOption4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnAdd.setBackground(new java.awt.Color(16, 168, 101));
        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Add Question");
        btnAdd.setBorderPainted(false);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnUpdate.setBackground(new java.awt.Color(37, 99, 235));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Update Question");
        btnUpdate.setBorderPainted(false);
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(220, 38, 38));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete Question");
        btnDelete.setBorderPainted(false);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout formPanelLayout = new javax.swing.GroupLayout(formPanel);
        formPanel.setLayout(formPanelLayout);
        formPanelLayout.setHorizontalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSubject)
                    .addComponent(lblQuestion)
                    .addComponent(lblCorrectAnswer))
                .addGap(15, 15, 15)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtSubject)
                    .addComponent(txtQuestion)
                    .addComponent(txtCorrectAnswer, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblOption1)
                    .addComponent(lblOption2)
                    .addComponent(lblOption3)
                    .addComponent(lblOption4))
                .addGap(15, 15, 15)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtOption1)
                    .addComponent(txtOption2)
                    .addComponent(txtOption3)
                    .addComponent(txtOption4, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        formPanelLayout.setVerticalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSubject)
                    .addComponent(txtSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOption1)
                    .addComponent(txtOption1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQuestion)
                    .addComponent(txtQuestion, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOption2)
                    .addComponent(txtOption2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCorrectAnswer)
                    .addComponent(txtCorrectAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOption3)
                    .addComponent(txtOption3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOption4)
                    .addComponent(txtOption4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1020, Short.MAX_VALUE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(btnBack)
                        .addGap(20, 20, 20)
                        .addComponent(lblTitle))
                    .addComponent(formPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40, 40, 40))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitle))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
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

    private void tblQuestionsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblQuestionsMouseClicked
        int row = tblQuestions.getSelectedRow();
        txtId.setText(tblQuestions.getValueAt(row, 0).toString());
        txtSubject.setText(tblQuestions.getValueAt(row, 1).toString());
        txtQuestion.setText(tblQuestions.getValueAt(row, 2).toString());
        txtOption1.setText(tblQuestions.getValueAt(row, 3).toString());
        txtOption2.setText(tblQuestions.getValueAt(row, 4).toString());
        txtOption3.setText(tblQuestions.getValueAt(row, 5).toString());
        txtOption4.setText(tblQuestions.getValueAt(row, 6).toString());
        txtCorrectAnswer.setText(tblQuestions.getValueAt(row, 7).toString());
    }//GEN-LAST:event_tblQuestionsMouseClicked

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String subject = txtSubject.getText();
        String question = txtQuestion.getText();
        String opt1 = txtOption1.getText();
        String opt2 = txtOption2.getText();
        String opt3 = txtOption3.getText();
        String opt4 = txtOption4.getText();
        String answer = txtCorrectAnswer.getText();

        if (subject.isEmpty() || question.isEmpty() || opt1.isEmpty() || opt2.isEmpty() || opt3.isEmpty() || opt4.isEmpty() || answer.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        Question q = new Question(0, subject, question, opt1, opt2, opt3, opt4, answer);
        QuizDAO dao = new QuizDAO();
        if (dao.addQuestion(q)) {
            JOptionPane.showMessageDialog(this, "Question Added Successfully");
            loadQuestions();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to Add Question");
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a question to update.");
            return;
        }

        int id = Integer.parseInt(txtId.getText());
        String subject = txtSubject.getText();
        String question = txtQuestion.getText();
        String opt1 = txtOption1.getText();
        String opt2 = txtOption2.getText();
        String opt3 = txtOption3.getText();
        String opt4 = txtOption4.getText();
        String answer = txtCorrectAnswer.getText();

        if (subject.isEmpty() || question.isEmpty() || opt1.isEmpty() || opt2.isEmpty() || opt3.isEmpty() || opt4.isEmpty() || answer.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        Question q = new Question(id, subject, question, opt1, opt2, opt3, opt4, answer);
        QuizDAO dao = new QuizDAO();
        if (dao.updateQuestion(q)) {
            JOptionPane.showMessageDialog(this, "Question Updated Successfully");
            loadQuestions();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to Update Question");
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a question to delete.");
            return;
        }

        int id = Integer.parseInt(txtId.getText());
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this question?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            QuizDAO dao = new QuizDAO();
            if (dao.deleteQuestion(id)) {
                JOptionPane.showMessageDialog(this, "Question Deleted Successfully");
                loadQuestions();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to Delete Question");
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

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
            java.util.logging.Logger.getLogger(QuizManagementFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new QuizManagementFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JPanel formPanel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCorrectAnswer;
    private javax.swing.JLabel lblOption1;
    private javax.swing.JLabel lblOption2;
    private javax.swing.JLabel lblOption3;
    private javax.swing.JLabel lblOption4;
    private javax.swing.JLabel lblQuestion;
    private javax.swing.JLabel lblSubject;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTable tblQuestions;
    private javax.swing.JTextField txtCorrectAnswer;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtOption1;
    private javax.swing.JTextField txtOption2;
    private javax.swing.JTextField txtOption3;
    private javax.swing.JTextField txtOption4;
    private javax.swing.JTextField txtQuestion;
    private javax.swing.JTextField txtSubject;
    // End of variables declaration//GEN-END:variables
}
