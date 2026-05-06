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
import java.sql.Connection;
import java.sql.PreparedStatement; // PAKAI INI
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Data_Anggota extends javax.swing.JFrame {
    /**
     * Creates new form Data_Anggota
     */
   public Data_Anggota() {
        initComponents();
        setTitle("FORM DATA ANGGOTA");
        this.setLocation(200, 100);
        setLocationRelativeTo(null);
        Koneksi_db.openConnection();
        refreshSiswa(); 
        BtnEdit.setEnabled(false);
    }
    
private void simpanSiswa() {
    String sql = "INSERT INTO data_anggota VALUES (?,?,?,?,?)";
    String jkel = "";

    try {
        
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        
        st.setString(1, TxtNis.getText());
        st.setString(2, TxtNama.getText());
        
        if (RbLk.isSelected()) jkel = "Laki - laki";
        else if (RbPl.isSelected()) jkel = "Perempuan";
        
        st.setString(3, jkel);
        st.setString(4, TxtTelp.getText());
        st.setString(5, cmbKls.getSelectedItem().toString());
        
        st.executeUpdate(); // Gunakan executeUpdate untuk INSERT/UPDATE/DELETE
        JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e);
        System.out.println(e);
    }
}

 private void editSiswa() {
    String sql = "UPDATE data_anggota SET Nama=?, Jenis_Kelamin=?, Telepon=?, Kelas=? WHERE Nis=?";

    try {
        // PERBAIKAN: Cukup gunakan PreparedStatement st = ...
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        String jkel = "";

        st.setString(1, TxtNama.getText());
        if (RbLk.isSelected()) jkel = "Laki - laki";
        else if (RbPl.isSelected()) jkel = "Perempuan";
        
        st.setString(2, jkel);
        st.setString(3, TxtTelp.getText());
        st.setString(4, cmbKls.getSelectedItem().toString());
        st.setString(5, TxtNis.getText()); // Ini untuk WHERE Nis=?

        st.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data Berhasil Diupdate");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e);
    }
}
  
  
private void hapusSiswa(String NIS) {
    String sql = "DELETE FROM data_anggota WHERE Nis=?";
    try {
        // PERBAIKAN: Gunakan PreparedStatement standar tanpa casting aneh-aneh
        PreparedStatement st = Koneksi_db.conn.prepareStatement(sql);
        st.setString(1, NIS);
        st.executeUpdate();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal Hapus: " + e.getMessage());
    }
}
  
  
private void tampilData(String NIS) {
    Statement st;
    java.sql.ResultSet rs;
    try {
        st =(Statement) Koneksi_db.conn.createStatement();
        String sql = "SELECT * FROM data_anggota WHERE nis='" + NIS + "'";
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
            TxtNis.setText(rs.getString("Nis"));
            TxtNama.setText(rs.getString("Nama"));
            if (rs.getString("Jenis_Kelamin").equals("Laki - laki")){
                RbLk.setSelected(true);
            }else 
                RbPl.setSelected(true);
            TxtTelp.setText(rs.getString("Telepon"));
            cmbKls.setSelectedItem(rs.getString("Kelas"));
        }
        JOptionPane.showMessageDialog(null, "Data Ditemukan");
        BtnEdit.setEnabled(true);
    } catch (java.sql.SQLException e){
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
   

//refresh siswa
// Contoh di refreshSiswa
public void refreshSiswa(){
    try {
        Statement st = Koneksi_db.conn.createStatement(); // Hapus (Statement)
        String sql = "SELECT * FROM data_anggota ORDER BY Nis ASC";
        ResultSet rs = st.executeQuery(sql); // Gunakan executeQuery untuk SELECT
        
        String[] Header = {"Nis","Nama","Jenis_Kelamin","Telepon","Kelas"};
        
        // Menghitung baris
        rs.last(); 
        int baris = rs.getRow();
        rs.beforeFirst();
        
        Object[][] dttbl = new Object[baris][5];
        int curbaris = 0;
        while(rs.next()){
            dttbl[curbaris][0] = rs.getString("Nis");
            dttbl[curbaris][1] = rs.getString("Nama");
            dttbl[curbaris][2] = rs.getString("Jenis_Kelamin");
            dttbl[curbaris][3] = rs.getString("Telepon");
            dttbl[curbaris][4] = rs.getString("Kelas");
            curbaris++;
        }
        TableAnggota.setModel(new DefaultTableModel(dttbl, Header));
    } catch (SQLException e){
        JOptionPane.showMessageDialog(null, "Gagal Refresh: " + e.getMessage());
    }
}

private void clearData(){
    TxtNis.setText("");
    TxtNama.setText("");
    BgJk.clearSelection();
    TxtTelp.setText("");
    cmbKls.setSelectedIndex(-1);
    TxtNis.requestFocus();
    BtnEdit.setEnabled(true);
    TxtNis.setEnabled(true);
}

void Keluar(){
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

        BgJk = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        TxtNis = new javax.swing.JTextField();
        TxtTelp = new javax.swing.JTextField();
        RbLk = new javax.swing.JRadioButton();
        RbPl = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        TxtNama = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbKls = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableAnggota = new javax.swing.JTable();
        BtnTambah = new javax.swing.JButton();
        BtnEdit = new javax.swing.JButton();
        BtnCari = new javax.swing.JButton();
        BtnKeluar = new javax.swing.JButton();
        BtnHapus = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 51, 102));
        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DATA ANGGOTA PERPUSTAKAAN UNIVERSITAS PAMULANG");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nis :");
        jLabel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Nama :");
        jLabel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Jenis Kelamin :");
        jLabel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        TxtNis.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        TxtNis.addActionListener(this::TxtNisActionPerformed);

        TxtTelp.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        TxtTelp.addActionListener(this::TxtTelpActionPerformed);

        BgJk.add(RbLk);
        RbLk.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RbLk.setForeground(new java.awt.Color(255, 255, 255));
        RbLk.setText("Laki - laki");
        RbLk.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white, java.awt.Color.white));
        RbLk.setBorderPainted(true);
        RbLk.addActionListener(this::RbLkActionPerformed);

        BgJk.add(RbPl);
        RbPl.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RbPl.setForeground(new java.awt.Color(255, 255, 255));
        RbPl.setText("Perempuan");
        RbPl.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white, java.awt.Color.white));
        RbPl.setBorderPainted(true);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Telepon :");
        jLabel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        TxtNama.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.white));
        TxtNama.addActionListener(this::TxtNamaActionPerformed);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Kelas :");
        jLabel6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));

        cmbKls.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "04TPLE001", "04TPLE002", "04TPLE003", "04TPLE004", "04TPLE005" }));
        cmbKls.addActionListener(this::cmbKlsActionPerformed);

        TableAnggota.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, new java.awt.Color(255, 255, 255), java.awt.Color.white, java.awt.Color.white));
        TableAnggota.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TableAnggota);

        BtnTambah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnTambah.setText("TAMBAH");
        BtnTambah.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        BtnTambah.addActionListener(this::BtnTambahActionPerformed);

        BtnEdit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnEdit.setText("EDIT");
        BtnEdit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        BtnEdit.addActionListener(this::BtnEditActionPerformed);

        BtnCari.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnCari.setText("CARI");
        BtnCari.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        BtnCari.addActionListener(this::BtnCariActionPerformed);

        BtnKeluar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnKeluar.setText("KELUAR");
        BtnKeluar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        BtnKeluar.addActionListener(this::BtnKeluarActionPerformed);

        BtnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnHapus.setText("HAPUS");
        BtnHapus.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black, java.awt.Color.black));
        BtnHapus.addActionListener(this::BtnHapusActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(45, 45, 45)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(RbPl)
                            .addComponent(RbLk)
                            .addComponent(TxtNis, javax.swing.GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE)
                            .addComponent(TxtTelp)
                            .addComponent(TxtNama))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(BtnTambah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(BtnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(62, 62, 62))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(BtnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(387, 387, 387))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cmbKls, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(188, 188, 188))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(219, 219, 219))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnTambah)
                            .addComponent(BtnEdit)
                            .addComponent(BtnCari)
                            .addComponent(BtnHapus)
                            .addComponent(TxtTelp, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtNis, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(43, 43, 43)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addComponent(RbLk)
                                .addGap(18, 18, 18)
                                .addComponent(RbPl))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(63, 63, 63)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbKls, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(BtnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 970, 470));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Nis :");
        hapusSiswa(strInput);
        if(strInput.isEmpty() == false ) {
            int jawab = javax.swing.JOptionPane.showConfirmDialog(null, "Kamu yakin ingin dihapus", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
            if (jawab == 0 ){
                hapusSiswa(strInput);
            }
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
            refreshSiswa();
            clearData();
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        // TODO add your handling code here:
        Keluar();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        // TODO add your handling code here:
        String strInput = JOptionPane.showInputDialog("Silahkan Masukkan Nis :");
        TxtNis.setEnabled(false);
        tampilData(strInput);
    }//GEN-LAST:event_BtnCariActionPerformed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        // TODO add your handling code here:
        editSiswa();
        refreshSiswa();
    }//GEN-LAST:event_BtnEditActionPerformed

    private void BtnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTambahActionPerformed
        // TODO add your handling code here:
        simpanSiswa();
        this.requestFocus();
        refreshSiswa();
        clearData();
    }//GEN-LAST:event_BtnTambahActionPerformed

    private void cmbKlsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKlsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKlsActionPerformed

    private void TxtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNamaActionPerformed

    private void RbLkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RbLkActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RbLkActionPerformed

    private void TxtTelpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtTelpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtTelpActionPerformed

    private void TxtNisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNisActionPerformed

    /**
     * @param args the command line arguments
     */
    
private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(Data_Anggota.class.getName());    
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
        java.awt.EventQueue.invokeLater(() -> new Data_Anggota().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup BgJk;
    private javax.swing.JButton BtnCari;
    private javax.swing.JButton BtnEdit;
    private javax.swing.JButton BtnHapus;
    private javax.swing.JButton BtnKeluar;
    private javax.swing.JButton BtnTambah;
    private javax.swing.JRadioButton RbLk;
    private javax.swing.JRadioButton RbPl;
    private javax.swing.JTable TableAnggota;
    private javax.swing.JTextField TxtNama;
    private javax.swing.JTextField TxtNis;
    private javax.swing.JTextField TxtTelp;
    private javax.swing.JComboBox<String> cmbKls;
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