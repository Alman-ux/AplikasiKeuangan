import javax.swing.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormInput extends JDialog {
    private JTextField txtJumlah;
    private JComboBox<String> cbTipe, cbKategori;
    private JTextArea txtCatatan;
    private boolean saved = false;

    // Komponen date picker
    private JSpinner datePicker;

    public FormInput(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        setTitle("Form Input Transaksi");
        setSize(430, 420);
        setLayout(null);
        setLocationRelativeTo(parent);
        initComponents();
    }

    private void initComponents() {

        // ======== MODERN UI STYLE ========
        UIManager.put("TextField.border", new javax.swing.border.LineBorder(new java.awt.Color(180, 180, 180), 1, true));
        UIManager.put("ComboBox.border", new javax.swing.border.LineBorder(new java.awt.Color(180, 180, 180), 1, true));
        UIManager.put("TextArea.border", new javax.swing.border.LineBorder(new java.awt.Color(180, 180, 180), 1, true));

        // ===================== TANGGAL =====================
        JLabel lblTanggal = new JLabel("Tanggal:");
        lblTanggal.setBounds(30, 20, 150, 25);
        add(lblTanggal);

        // Date picker JSpinner
        datePicker = new JSpinner(new SpinnerDateModel());
        datePicker.setBounds(180, 20, 180, 28);

        JSpinner.DateEditor editor = new JSpinner.DateEditor(datePicker, "yyyy-MM-dd");
        datePicker.setEditor(editor);

        add(datePicker);

        // ===================== TIPE =====================
        JLabel lblTipe = new JLabel("Tipe:");
        lblTipe.setBounds(30, 70, 150, 25);
        add(lblTipe);

        cbTipe = new JComboBox<>(new String[]{"INCOME", "EXPENSE"});
        cbTipe.setBounds(180, 70, 180, 28);
        add(cbTipe);

        // ===================== KATEGORI =====================
        JLabel lblKategori = new JLabel("Kategori:");
        lblKategori.setBounds(30, 120, 150, 25);
        add(lblKategori);

        cbKategori = new JComboBox<>(new String[]{
                "Gaji", "Bonus", "Makanan", "Transport", "Belanja", 
                "Kesehatan", "Tagihan", "Hiburan", "Lainnya"
        });
        cbKategori.setEditable(true); // Bisa ketik manual jika perlu
        cbKategori.setBounds(180, 120, 180, 28);
        add(cbKategori);

        // ===================== JUMLAH =====================
        JLabel lblJumlah = new JLabel("Jumlah:");
        lblJumlah.setBounds(30, 170, 150, 25);
        add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(180, 170, 180, 28);
        add(txtJumlah);

        // ===================== CATATAN =====================
        JLabel lblCatatan = new JLabel("Catatan:");
        lblCatatan.setBounds(30, 220, 150, 25);
        add(lblCatatan);

        txtCatatan = new JTextArea();
        JScrollPane sp = new JScrollPane(txtCatatan);
        sp.setBounds(180, 220, 180, 70);
        add(sp);

        // ===================== BUTTON =====================
        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(90, 310, 110, 35);
        btnSimpan.setBackground(new java.awt.Color(0, 123, 255));
        btnSimpan.setForeground(java.awt.Color.WHITE);
        btnSimpan.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 123, 255), 1, true));
        add(btnSimpan);

        JButton btnBatal = new JButton("Batal");
        btnBatal.setBounds(220, 310, 110, 35);
        btnBatal.setBackground(new java.awt.Color(220, 53, 69));
        btnBatal.setForeground(java.awt.Color.WHITE);
        btnBatal.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(220, 53, 69), 1, true));
        add(btnBatal);

        // ===================== EVENT =====================
        btnSimpan.addActionListener(e -> {
            if (validasiInput()) {
                saved = true;
                dispose();
            }
        });

        btnBatal.addActionListener(e -> {
            saved = false;
            dispose();
        });
    }

    // ==========================================================
    //                  VALIDASI INPUT
    // ==========================================================
    private boolean validasiInput() {

        // Validasi jumlah angka
        if (txtJumlah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jumlah tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            Double.parseDouble(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah harus angka!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validasi tanggal format
        if (!cekTanggalValid(getTanggal())) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus yyyy-MM-dd", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private boolean cekTanggalValid(String tgl) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false); // Tidak menerima tanggal salah (misal 2024-13-99)

        try {
            sdf.parse(tgl);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    // ==========================================================
    //                  GETTER VALUE
    // ==========================================================
    public boolean isSaved() { return saved; }

    public String getTanggal() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format((Date) datePicker.getValue());
    }

    public String getTipe() { return cbTipe.getSelectedItem().toString(); }

    public String getKategori() { return cbKategori.getSelectedItem().toString(); }

    public double getJumlah() { return Double.parseDouble(txtJumlah.getText()); }

    public String getCatatan() { return txtCatatan.getText(); }

    // ==========================================================
    //                  SETTER (MODE EDIT)
    // ==========================================================
    public void setFields(String tanggal, String tipe, String kategori, double jumlah, String catatan) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(tanggal);
            datePicker.setValue(date);
        } catch (Exception e) {}

        cbTipe.setSelectedItem(tipe);
        cbKategori.setSelectedItem(kategori);
        txtJumlah.setText(String.valueOf(jumlah));
        txtCatatan.setText(catatan);
    }
}