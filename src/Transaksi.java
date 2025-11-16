public class Transaksi {
    private int id;
    private String tanggal;
    private String tipe;
    private String kategori;
    private double jumlah;
    private String catatan;

    public Transaksi(int id, String tanggal, String tipe, String kategori, double jumlah, String catatan) {
        this.id = id;
        this.tanggal = tanggal;
        this.tipe = tipe;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.catatan = catatan;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public String getTanggal() { return tanggal; }
    public String getTipe() { return tipe; }
    public String getKategori() { return kategori; }
    public double getJumlah() { return jumlah; }
    public String getCatatan() { return catatan; }

    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setTipe(String tipe) { this.tipe = tipe; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setJumlah(double jumlah) { this.jumlah = jumlah; }
    public void setCatatan(String catatan) { this.catatan = catatan; }
}