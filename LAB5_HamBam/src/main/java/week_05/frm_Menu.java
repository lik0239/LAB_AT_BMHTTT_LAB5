package week_05;

/**
 * Cửa sổ chính - LAB 5 Hàm băm, Chứng chỉ số, BCrypt.
 */
public class frm_Menu extends javax.swing.JFrame {

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_md5 = new javax.swing.JButton();
        btn_sha = new javax.swing.JButton();
        btn_file = new javax.swing.JButton();
        btn_ssl = new javax.swing.JButton();
        btn_bcrypt = new javax.swing.JButton();
        btn_sql = new javax.swing.JButton();
        btn_history = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LAB 5 - Hàm băm");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabel1.setText("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");

        jLabel2.setText("Chọn bài để mở form tương ứng:");

        btn_md5.setText("5.1 MD5");
        btn_md5.addActionListener(evt -> btn_md5ActionPerformed(evt));

        btn_sha.setText("5.2 SHA");
        btn_sha.addActionListener(evt -> btn_shaActionPerformed(evt));

        btn_file.setText("5.3 File Hash");
        btn_file.addActionListener(evt -> btn_fileActionPerformed(evt));

        btn_ssl.setText("5.4 Chứng chỉ X.509");
        btn_ssl.addActionListener(evt -> btn_sslActionPerformed(evt));

        btn_bcrypt.setText("5.5 BCrypt");
        btn_bcrypt.addActionListener(evt -> btn_bcryptActionPerformed(evt));

        btn_sql.setText("Kết nối SQL Server");
        btn_sql.addActionListener(evt -> btn_sqlActionPerformed(evt));

        btn_history.setText("Xem lịch sử băm");
        btn_history.addActionListener(evt -> btn_historyActionPerformed(evt));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 640, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 640, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_md5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_sha, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_file, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_ssl, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_bcrypt, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_sql, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_history, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_md5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_sql, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_sha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_history, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(btn_file, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btn_ssl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btn_bcrypt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        pack();
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_MD5().setVisible(true);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SHA().setVisible(true);
    }

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_FileHash().setVisible(true);
    }

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SSL().setVisible(true);
    }

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_BCrypt().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }

    private javax.swing.JButton btn_bcrypt;
    private javax.swing.JButton btn_file;
    private javax.swing.JButton btn_history;
    private javax.swing.JButton btn_md5;
    private javax.swing.JButton btn_sha;
    private javax.swing.JButton btn_sql;
    private javax.swing.JButton btn_ssl;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
}
