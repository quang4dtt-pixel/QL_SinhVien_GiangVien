package view;

public class MainForm extends javax.swing.JFrame {

    public MainForm() {
        initComponents();
        setSize(520, 320);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        pnlButtons = new javax.swing.JPanel();
        btnSV = new javax.swing.JButton();
        btnGV = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HỆ THỐNG QUẢN LÝ SINH VIÊN / GIẢNG VIÊN");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        lblTitle.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("PHẦN MỀM QUẢN LÝ SINH VIÊN - GIẢNG VIÊN");
        lblTitle.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 10, 10, 10));
        getContentPane().add(lblTitle, java.awt.BorderLayout.NORTH);

        pnlButtons.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 90, 30, 90));
        pnlButtons.setLayout(new java.awt.GridLayout(3, 1, 12, 12));

        btnSV.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSV.setText("1. Quản lý Sinh viên");
        btnSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSVActionPerformed(evt);
            }
        });
        pnlButtons.add(btnSV);

        btnGV.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnGV.setText("2. Quản lý Giảng viên");
        btnGV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGVActionPerformed(evt);
            }
        });
        pnlButtons.add(btnGV);

        btnExit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnExit.setText("3. Thoát chương trình");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });
        pnlButtons.add(btnExit);

        getContentPane().add(pnlButtons, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSVActionPerformed
        new SinhVienForm().setVisible(true);
    }//GEN-LAST:event_btnSVActionPerformed

    private void btnGVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGVActionPerformed
        new GiangVienForm().setVisible(true);
    }//GEN-LAST:event_btnGVActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnExitActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnGV;
    private javax.swing.JButton btnSV;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlButtons;
    // End of variables declaration//GEN-END:variables
}
