package gui;

import javax.swing.JOptionPane;

public class StudentPanel extends javax.swing.JFrame {

    private String studentName;

    public StudentPanel() {
        initComponents();
    }

    public StudentPanel(String studentName) {
        initComponents();
        this.studentName = studentName;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sidebarPanel = new javax.swing.JPanel();
        btnPlanner = new javax.swing.JButton();
        btnNotes = new javax.swing.JButton();
        btnQuiz = new javax.swing.JButton();
        btnDoubts = new javax.swing.JButton();
        btnProgress = new javax.swing.JButton();
        btnLeaderboard = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        mainPanel = new javax.swing.JPanel();
        lblStudent = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1100, 750));

        sidebarPanel.setBackground(new java.awt.Color(15, 23, 42));

        btnPlanner.setBackground(new java.awt.Color(30, 41, 59));
        btnPlanner.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnPlanner.setForeground(new java.awt.Color(226, 232, 240));
        btnPlanner.setText("Study Planner");
        btnPlanner.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPlanner.setBorderPainted(false);
        btnPlanner.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlannerActionPerformed(evt);
            }
        });

        btnNotes.setBackground(new java.awt.Color(30, 41, 59));
        btnNotes.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNotes.setForeground(new java.awt.Color(226, 232, 240));
        btnNotes.setText("Notes");
        btnNotes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNotes.setBorderPainted(false);
        btnNotes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNotesActionPerformed(evt);
            }
        });

        btnQuiz.setBackground(new java.awt.Color(30, 41, 59));
        btnQuiz.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnQuiz.setForeground(new java.awt.Color(226, 232, 240));
        btnQuiz.setText("Quiz");
        btnQuiz.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnQuiz.setBorderPainted(false);
        btnQuiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuizActionPerformed(evt);
            }
        });

        btnDoubts.setBackground(new java.awt.Color(30, 41, 59));
        btnDoubts.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnDoubts.setForeground(new java.awt.Color(226, 232, 240));
        btnDoubts.setText("Doubts");
        btnDoubts.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDoubts.setBorderPainted(false);
        btnDoubts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDoubtsActionPerformed(evt);
            }
        });

        btnProgress.setBackground(new java.awt.Color(30, 41, 59));
        btnProgress.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnProgress.setForeground(new java.awt.Color(226, 232, 240));
        btnProgress.setText("Progress");
        btnProgress.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProgress.setBorderPainted(false);
        btnProgress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgressActionPerformed(evt);
            }
        });

        btnLeaderboard.setBackground(new java.awt.Color(30, 41, 59));
        btnLeaderboard.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnLeaderboard.setForeground(new java.awt.Color(226, 232, 240));
        btnLeaderboard.setText("Leaderboard");
        btnLeaderboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLeaderboard.setBorderPainted(false);
        btnLeaderboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLeaderboardActionPerformed(evt);
            }
        });

        btnLogout.setBackground(new java.awt.Color(220, 38, 38));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.setBorderPainted(false);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sidebarPanelLayout = new javax.swing.GroupLayout(sidebarPanel);
        sidebarPanel.setLayout(sidebarPanelLayout);
        sidebarPanelLayout.setHorizontalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPlanner, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNotes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnQuiz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDoubts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProgress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLeaderboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        sidebarPanelLayout.setVerticalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(btnPlanner, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnQuiz, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnDoubts, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnProgress, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnLeaderboard, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 280, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );

        mainPanel.setBackground(new java.awt.Color(245, 247, 250));

        lblStudent.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblStudent.setForeground(new java.awt.Color(17, 24, 39));
        lblStudent.setText("Student Dashboard");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(lblStudent)
                .addContainerGap(500, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(lblStudent)
                .addContainerGap(650, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 750, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 750, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPlannerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlannerActionPerformed
        new PlannerFrame(studentName).setVisible(true);
    }//GEN-LAST:event_btnPlannerActionPerformed

    private void btnNotesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNotesActionPerformed
        new ViewNotesFrame().setVisible(true);
    }//GEN-LAST:event_btnNotesActionPerformed

    private void btnQuizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuizActionPerformed
        new QuizFrame(studentName).setVisible(true);
    }//GEN-LAST:event_btnQuizActionPerformed

    private void btnDoubtsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDoubtsActionPerformed
        new DoubtFrame(studentName).setVisible(true);
    }//GEN-LAST:event_btnDoubtsActionPerformed

    private void btnProgressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgressActionPerformed
        new ProgressFrame(studentName).setVisible(true);
    }//GEN-LAST:event_btnProgressActionPerformed

    private void btnLeaderboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLeaderboardActionPerformed
        new LeaderboardFrame().setVisible(true);
    }//GEN-LAST:event_btnLeaderboardActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentPanel().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDoubts;
    private javax.swing.JButton btnLeaderboard;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNotes;
    private javax.swing.JButton btnPlanner;
    private javax.swing.JButton btnProgress;
    private javax.swing.JButton btnQuiz;
    private javax.swing.JLabel lblStudent;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel sidebarPanel;
    // End of variables declaration//GEN-END:variables
}
