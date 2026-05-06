/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author novri faudzan
 */
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import java.sql.ResultSet;


public class Data_Buku extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Data_Buku.class.getName());

    /**
     * Creates new form Data_Buku
     */
    public Data_Buku() {
        initComponents();
        setTitle("FORM DATA BUKU");
        this.setLocation(200, 100);
        setLocationRelativeTo(null);
        Koneksi_db.openConnection();
        refreshBuku(); 
        BtnEdit.setEnabled(false);
    }
    
    private void simpanBuku(){
        String sql = "INSERT INTO data_buku VALUES (?,?,?,?,?)";
    try {
        
        java.sql.PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        
        st.setString(1, TxtKode.getText());
        st.setString(2, TxtJudul.getText());
        st.setString(3, TxtPengarang.getText());
        st.setString(4, TxtPenerbit.getText());
        String tanggal = new SimpleDateFormat("yyy-MM-dd").format(TahunTerbit.getDate());
        st.setString(5, tanggal);
        st.executeUpdate(); 
        
        JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e);
        System.out.println(e);
    }
    }
    
    private void editBuku(){
        String sql = "UPDATE data_buku SET Kode_Buku=?, Judul_Buku=?, Pengarang=?, Penerbit=?, Tahun_Terbit=? WHERE Kode_Buku=?";
       
    try {
        java.sql.PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);

        st.setString(1, TxtKode.getText());
        st.setString(2, TxtJudul.getText());
        st.setString(3, TxtPengarang.getText());
        st.setString(4, TxtPenerbit.getText());
        String tanggal = new SimpleDateFormat("yyy-MM-dd").format(TahunTerbit.getDate());
        st.setString(5, tanggal);
        
        st.setString(6, TxtKode.getText());
        st.executeUpdate(); 

        JOptionPane.showMessageDialog(null, "Data Berhasil Diupdate");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e);
        System.out.println(e);
    }
    }
    
    private void hapusBuku(String KODE){
         String sql = "DELETE FROM data_buku WHERE Kode_Buku='"+KODE+"'";
    try {
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.executeUpdate(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null,   e.getMessage());
    }
    }
    
    private void tampilBuku(String KODE){
         java.sql.Statement st;
         java.sql.ResultSet rs;
    try {
        st =(java.sql.Statement) Koneksi_db.conn.createStatement();
        String sql = "SELECT * FROM data_buku WHERE Kode_Buku='" + KODE + "'";
        st.execute(sql);
        rs = st.getResultSet();
        int baris=0;
        rs.beforeFirst();
        while (rs.next()){
            baris= rs.getRow();
        }
        if (baris>0){
            rs.beforeFirst();
            rs.next();
            TxtKode.setText(rs.getString("Kode_Buku"));
            TxtJudul.setText(rs.getString("Judul_Buku"));
            TxtPengarang.setText(rs.getString("Pengarang"));
            TxtPenerbit.setText(rs.getString("Penerbit"));
            TahunTerbit.setDate(rs.getDate("Tahun_Terbit"));
        }
        JOptionPane.showMessageDialog(null, "Data Ditemukan");
        BtnEdit.setEnabled(true);
    } catch (java.sql.SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }
    
    
    public void refreshBuku(){
        try {
        java.sql.Statement st = Koneksi_db.conn.createStatement(); // Hapus (Statement)
        String sql = "SELECT * FROM data_buku ORDER BY Kode_Buku ASC";
        ResultSet rs = st.executeQuery(sql); // Gunakan executeQuery untuk SELECT
        
        String[] Header = {"Kode_Buku","Judul_Buku","Pengarang","Penerbit","Tahun_Terbit"};
       
        // Menghitung baris
        rs.last(); 
        int baris = rs.getRow();
        rs.beforeFirst();
        
        Object[][] dttbl = new Object[baris][5];
        int curbaris = 0;
        while(rs.next()){
            dttbl[curbaris][0] = rs.getString("Kode_Buku");
            dttbl[curbaris][1] = rs.getString("Judul_Buku");
            dttbl[curbaris][2] = rs.getString("Pengarang");
            dttbl[curbaris][3] = rs.getString("Penerbit");
            dttbl[curbaris][4] = rs.getString("Tahun_Terbit");
            curbaris++;
        }
        TableBuku.setModel(new DefaultTableModel(dttbl, Header));
    } catch (SQLException e){
        JOptionPane.showMessageDialog(null, "Gagal Refresh: " + e.getMessage());
    }
    }
    
    private void clearBuku(){
        TxtKode.setText("");
        TxtJudul.setText("");
        TxtPengarang.setText("");
        TxtPenerbit.setText("");
        TxtKode.requestFocus();
        BtnEdit.setEnabled(true);
        TxtKode.setEnabled(true);
    }
    
    void keluar(){
        int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin keluar", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
        if (jawab==0) this.dispose();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        TxtPenerbit = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        TxtKode = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TxtJudul = new javax.swing.JTextField();
        TxtPengarang = new javax.swing.JTextField();
        TahunTerbit = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableBuku = new javax.swing.JTable();
        BtnEdit = new javax.swing.JButton();
        BtnTambah = new javax.swing.JButton();
        BtnCari = new javax.swing.JButton();
        BtnHapus = new javax.swing.JButton();
        BtnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 51, 102));
        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.white, java.awt.Color.black, java.awt.Color.black));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DATA BUKU PERPUSTAKAAN UNIVERSITAS PAMULANG");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, 500, 50));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Pengarang :");
        jLabel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, 100, -1));

        TxtPenerbit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(TxtPenerbit, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 310, 173, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Kode Buku :");
        jLabel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 100, -1));

        TxtKode.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(TxtKode, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 70, 173, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Judul Buku :");
        jLabel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white, java.awt.Color.black));
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 100, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Penerbit :");
        jLabel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 310, 100, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Tahun Terbit :");
        jLabel6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, -1, -1));

        TxtJudul.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        TxtJudul.addActionListener(this::TxtJudulActionPerformed);
        jPanel1.add(TxtJudul, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 140, 173, -1));

        TxtPengarang.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(TxtPengarang, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 220, 173, -1));

        TahunTerbit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        jPanel1.add(TahunTerbit, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 400, 122, -1));

        TableBuku.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        TableBuku.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TableBuku.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(TableBuku);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 210, 590, 220));

        BtnEdit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnEdit.setText("Edit");
        BtnEdit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        BtnEdit.addActionListener(this::BtnEditActionPerformed);
        jPanel1.add(BtnEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 140, 110, -1));

        BtnTambah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnTambah.setText("Tambah");
        BtnTambah.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        BtnTambah.addActionListener(this::BtnTambahActionPerformed);
        jPanel1.add(BtnTambah, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 70, 104, -1));

        BtnCari.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnCari.setText("Cari");
        BtnCari.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        BtnCari.addActionListener(this::BtnCariActionPerformed);
        jPanel1.add(BtnCari, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 70, 100, -1));

        BtnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnHapus.setText("Hapus");
        BtnHapus.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);
        jPanel1.add(BtnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 140, 100, -1));

        BtnKeluar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnKeluar.setText("Keluar");
        BtnKeluar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        BtnKeluar.addActionListener(this::BtnKeluarActionPerformed);
        jPanel1.add(BtnKeluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 447, 145, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1060, 510));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        // TODO add your handling code here:
        keluar();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Kode_Buku Yang Akan Dihapus :");
        hapusBuku(strInput);
        if(strInput.isEmpty() == false ) {
            int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin dihapus", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
            if (jawab == 0 ){
                hapusBuku(strInput);
            }
            JOptionPane.showMessageDialog(null, "Buku Berhasil Dihapus");
            refreshBuku();
            clearBuku();
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Kode_Buku :");
        TxtKode.setEnabled(false);
        tampilBuku(strInput);
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        // TODO add your handling code here:
        simpanBuku();
        this.requestFocus();
        refreshBuku();
        clearBuku();
    }//GEN-LAST:event_BtnTambahActionPerformed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        // TODO add your handling code here:
        editBuku();
        refreshBuku();
    }//GEN-LAST:event_BtnEditActionPerformed

    private void TxtJudulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtJudulActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtJudulActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Data_Buku().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCari;
    private javax.swing.JButton BtnEdit;
    private javax.swing.JButton BtnHapus;
    private javax.swing.JButton BtnKeluar;
    private javax.swing.JButton BtnTambah;
    private javax.swing.JTable TableBuku;
    private com.toedter.calendar.JDateChooser TahunTerbit;
    private javax.swing.JTextField TxtJudul;
    private javax.swing.JTextField TxtKode;
    private javax.swing.JTextField TxtPenerbit;
    private javax.swing.JTextField TxtPengarang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
