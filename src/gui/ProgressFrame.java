package gui;

import dao.ProgressDAO;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import model.Progress;

/**
 *
 * @author Pratham
 */
public class ProgressFrame extends javax.swing.JFrame {

    private String studentName;

    public ProgressFrame() {
        initComponents();
    }

    public ProgressFrame(String studentName) {
        this.studentName = studentName;
        initComponents();
        loadProgress();
    }

    private void loadProgress() {
        ProgressDAO dao = new ProgressDAO();
        ArrayList<Progress> list = dao.getProgressByStudent(studentName);
        DefaultTableModel model = (DefaultTableModel) tblProgress.getModel();
        model.setRowCount(0);
        
        double totalPercentage = 0;
        int totalNotes = 0;
        int totalMarks = 0;
        int count = 0;
        
        for (Progress p : list) {
            model.addRow(new Object[]{
                p.getId(),
                p.getSubject(),
                p.getMarks(),
                p.getPercentage()
            });
            totalPercentage += p.getPercentage();
            totalNotes += p.getNotesCompleted();
            totalMarks += p.getMarks();
            count++;
        }
        
        if (count > 0) {
            double avg = totalPercentage / count;
            lblOverall.setText("Overall Completion: " + String.format("%.2f", avg) + "%  |  Quiz Score: " + totalMarks + "  |  Completed Notes: " + totalNotes);
        } else {
            lblOverall.setText("Overall Completion: 0%  |  Quiz Score: 0  |  Completed Notes: 0");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        lblTitle = new javax.swing.JLabel();
        summaryPanel = new javax.swing.JPanel();
        lblOverall = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProgress = new javax.swing.JTable();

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
        lblTitle.setText("My Progress");

        summaryPanel.setBackground(new java.awt.Color(255, 255, 255));

        lblOverall.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblOverall.setForeground(new java.awt.Color(37, 99, 235));
        lblOverall.setText("Overall Percentage: 0%");

        org.jdesktop.layout.GroupLayout summaryPanelLayout = new org.jdesktop.layout.GroupLayout(summaryPanel);
        summaryPanel.setLayout(summaryPanelLayout);
        summaryPanelLayout.setHorizontalGroup(
            summaryPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(summaryPanelLayout.createSequentialGroup()
                .add(30, 30, 30)
                .add(lblOverall, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .add(30, 30, 30))
        );
        summaryPanelLayout.setVerticalGroup(
            summaryPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(summaryPanelLayout.createSequentialGroup()
                .add(20, 20, 20)
                .add(lblOverall)
                .add(20, 20, 20))
        );

        tblProgress.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblProgress.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Subject", "Marks", "Percentage"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProgress.setRowHeight(30);
        jScrollPane1.setViewportView(tblProgress);

        org.jdesktop.layout.GroupLayout mainPanelLayout = new org.jdesktop.layout.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(mainPanelLayout.createSequentialGroup()
                .add(40, 40, 40)
                .add(mainPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(mainPanelLayout.createSequentialGroup()
                        .add(btnBack)
                        .add(20, 20, 20)
                        .add(lblTitle))
                    .add(jScrollPane1, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 1020, Short.MAX_VALUE)
                    .add(summaryPanel, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .add(40, 40, 40))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(mainPanelLayout.createSequentialGroup()
                .add(30, 30, 30)
                .add(mainPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.BASELINE)
                    .add(btnBack, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 35, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(lblTitle))
                .add(20, 20, 20)
                .add(summaryPanel, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(20, 20, 20)
                .add(jScrollPane1, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 550, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        org.jdesktop.layout.GroupLayout layout = new org.jdesktop.layout.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(mainPanel, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(mainPanel, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ProgressFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblOverall;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel summaryPanel;
    private javax.swing.JTable tblProgress;
    // End of variables declaration//GEN-END:variables
}
