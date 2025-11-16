import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author noori
 */
public class FormKeuangan extends javax.swing.JFrame {
    ArrayList<Transaksi> list = new ArrayList<>();
    int nextId = 1;

   public FormKeuangan() {
    initComponents();
    muatDataDariFile();
    tampilData();
    aturTabel(); 

}

   // Method untuk mempercantik tampilan JTable
private void aturTabel() {
    // Supaya tabel tidak bisa diketik langsung
    tblTransaksi.setDefaultEditor(Object.class, null);

    // Header tabel
    tblTransaksi.getTableHeader().setReorderingAllowed(false);
    tblTransaksi.getTableHeader().setResizingAllowed(true);
    tblTransaksi.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tblTransaksi.getTableHeader().setOpaque(false);
    tblTransaksi.getTableHeader().setBackground(new java.awt.Color(51, 153, 255));
    tblTransaksi.getTableHeader().setForeground(java.awt.Color.WHITE);

    // Lebar kolom
    tblTransaksi.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
    tblTransaksi.getColumnModel().getColumn(1).setPreferredWidth(100); // Tanggal
    tblTransaksi.getColumnModel().getColumn(2).setPreferredWidth(80);  // Tipe
    tblTransaksi.getColumnModel().getColumn(3).setPreferredWidth(100); // Kategori
    tblTransaksi.getColumnModel().getColumn(4).setPreferredWidth(100); // Jumlah
    tblTransaksi.getColumnModel().getColumn(5).setPreferredWidth(200); // Catatan

    // Rata tengah untuk teks kecuali jumlah
    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    for (int i = 0; i < 5; i++) {
        tblTransaksi.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }

    // Rata kanan untuk kolom jumlah
    javax.swing.table.DefaultTableCellRenderer rightRenderer = new javax.swing.table.DefaultTableCellRenderer();
    rightRenderer.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    tblTransaksi.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);

    // Warna baris bergantian + warna berdasarkan tipe
    tblTransaksi.setRowHeight(25);
    tblTransaksi.setSelectionBackground(new java.awt.Color(102, 178, 255));
    tblTransaksi.setSelectionForeground(java.awt.Color.BLACK);
    tblTransaksi.setShowGrid(true);
    tblTransaksi.setGridColor(new java.awt.Color(220, 220, 220));

    tblTransaksi.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table,
                Object value, boolean isSelected, boolean hasFocus, int row, int column) {

            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                String tipe = table.getValueAt(row, 2).toString(); // kolom Tipe
                if (tipe.equalsIgnoreCase("INCOME")) {
                    c.setBackground(new java.awt.Color(198, 239, 206)); // hijau muda
                } else if (tipe.equalsIgnoreCase("EXPENSE")) {
                    c.setBackground(new java.awt.Color(255, 199, 206)); // merah muda
                } else { // default warna bergantian
                    if (row % 2 == 0) c.setBackground(new java.awt.Color(245, 245, 245));
                    else c.setBackground(java.awt.Color.WHITE);
                }
            }

            // Rata tengah untuk semua kolom kecuali jumlah
            if (column != 4) setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            else setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

            return c;
        }
    });
}

    
        private void tampilData() {
        DefaultTableModel model = (DefaultTableModel) tblTransaksi.getModel();
        model.setRowCount(0);
        double totalIn = 0, totalOut = 0;

        for (Transaksi t : list) {
            Object[] row = {
                t.getId(),
                t.getTanggal(),
                t.getTipe(),
                t.getKategori(),
                t.getJumlah(),
                t.getCatatan()
            };
            model.addRow(row);
            if (t.getTipe().equals("INCOME")) totalIn += t.getJumlah();
            else totalOut += t.getJumlah();
        }

        java.text.DecimalFormat df = new java.text.DecimalFormat("#,###");
lblIncome.setText("Pemasukan: " + df.format(totalIn));
lblExpense.setText("Pengeluaran: " + df.format(totalOut));
lblBalance.setText("Saldo: " + df.format(totalIn - totalOut));

        
        }
        
        // ================== FITUR IMPOR OTOMATIS ==================
private void muatDataDariFile() {
    try {
        java.io.File file = new java.io.File("data_keuangan.csv");
        if (!file.exists()) return; // kalau belum ada file, langsung keluar

        java.util.Scanner scanner = new java.util.Scanner(file);
        list.clear();
        nextId = 1;

        // lewati header (baris pertama)
        if (scanner.hasNextLine()) scanner.nextLine();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",", -1);
            if (parts.length >= 6) {
                Transaksi t = new Transaksi(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    parts[2],
                    parts[3],
                    Double.parseDouble(parts[4]),
                    parts[5]
                );
                list.add(t);
                nextId = Math.max(nextId, t.getId() + 1);
            }
        }
        scanner.close();
        tampilData(); // tampilkan di tabel
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
    }
}

        



    /**
     * Creates new form FormKeuangan
     */
    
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
        lblIncome = new javax.swing.JLabel();
        lblExpense = new javax.swing.JLabel();
        lblBalance = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTransaksi = new javax.swing.JTable();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnImpor = new javax.swing.JButton();
        btnEkspor = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("APLIKASI KEUANGAN PRIBADI");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        lblIncome.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblIncome.setText("Pemasukan :");

        lblExpense.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblExpense.setText("Pengeluaran :");

        lblBalance.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblBalance.setText("Saldo :");

        tblTransaksi.setBackground(new java.awt.Color(255, 51, 255));
        tblTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tanggal", "Tipe", "Kategori", "Jumlah", "Catatan"
            }
        ));
        jScrollPane1.setViewportView(tblTransaksi);

        btnTambah.setBackground(new java.awt.Color(102, 153, 255));
        btnTambah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUbah.setBackground(new java.awt.Color(255, 102, 102));
        btnUbah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUbah.setForeground(new java.awt.Color(255, 255, 255));
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(153, 0, 0));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnImpor.setBackground(new java.awt.Color(255, 153, 153));
        btnImpor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnImpor.setForeground(new java.awt.Color(255, 255, 255));
        btnImpor.setText("Impor");
        btnImpor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImporActionPerformed(evt);
            }
        });

        btnEkspor.setBackground(new java.awt.Color(51, 51, 255));
        btnEkspor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEkspor.setForeground(new java.awt.Color(255, 255, 255));
        btnEkspor.setText("Ekspor");
        btnEkspor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEksporActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(91, 91, 91)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUbah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnTambah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnImpor, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnEkspor, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblBalance)
                            .addComponent(lblExpense)
                            .addComponent(lblIncome))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblIncome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblExpense)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblBalance)
                .addGap(54, 54, 54)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnImpor)
                    .addComponent(btnHapus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUbah)
                    .addComponent(btnEkspor))
                .addGap(0, 50, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
FormInput input = new FormInput(this, true);
input.setVisible(true);
if (input.isSaved()) {
    Transaksi t = new Transaksi(
        nextId++,
        input.getTanggal(),
        input.getTipe(),
        input.getKategori(),
        input.getJumlah(),
        input.getCatatan()
    );
    list.add(t);
    tampilData();
}
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
int row = tblTransaksi.getSelectedRow();
if (row >= 0) {
    Transaksi t = list.get(row);
    FormInput input = new FormInput(this, true);
    input.setFields(t.getTanggal(), t.getTipe(), t.getKategori(), t.getJumlah(), t.getCatatan());
    input.setVisible(true);
    if (input.isSaved()) {
        t.setTanggal(input.getTanggal());
        t.setTipe(input.getTipe());
        t.setKategori(input.getKategori());
        t.setJumlah(input.getJumlah());
        t.setCatatan(input.getCatatan());
        tampilData();
    }
} else {
    JOptionPane.showMessageDialog(this, "Pilih data yang ingin diubah!");
}
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
int row = tblTransaksi.getSelectedRow();
if (row >= 0) {
    int konfirmasi = JOptionPane.showConfirmDialog(
        this,
        "Yakin ingin menghapus transaksi ini?",
        "Konfirmasi Hapus",
        JOptionPane.YES_NO_OPTION
    );
    if (konfirmasi == JOptionPane.YES_OPTION) {
        list.remove(row);
        tampilData();
    }
} else {
    JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
}
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnImporActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImporActionPerformed
                                         
    // Memanggil method untuk memuat data dari file CSV
    muatDataDariFile();
    
    // Memberi konfirmasi kepada user
    JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari data_keuangan.csv");


    }//GEN-LAST:event_btnImporActionPerformed

    private void btnEksporActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEksporActionPerformed
                                         
    try {
        java.io.FileWriter writer = new java.io.FileWriter("data_keuangan.csv");
        writer.write("ID,Tanggal,Tipe,Kategori,Jumlah,Catatan\n");
        for (Transaksi t : list) {
            writer.write(t.getId() + "," +
                         t.getTanggal() + "," +
                         t.getTipe() + "," +
                         t.getKategori() + "," +
                         t.getJumlah() + "," +
                         t.getCatatan().replace(",", ";") + "\n");
        }
        writer.close();
        JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke data_keuangan.csv");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menyimpan file: " + e.getMessage());
    }


        // TODO add your handling code here:
    }//GEN-LAST:event_btnEksporActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormKeuangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormKeuangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormKeuangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormKeuangan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormKeuangan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEkspor;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnImpor;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBalance;
    private javax.swing.JLabel lblExpense;
    private javax.swing.JLabel lblIncome;
    private javax.swing.JTable tblTransaksi;
    // End of variables declaration//GEN-END:variables
}
