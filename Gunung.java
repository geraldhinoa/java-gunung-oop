public abstract class Gunung {
    private String nama;
    private int ketinggian;
    private String deskripsi;
    private String fotoUrl;

    public Gunung(String nama, int ketinggian, String deskripsi, String fotoUrl) {
        this.nama = nama;
        this.ketinggian = ketinggian;
        this.deskripsi = deskripsi;
        this.fotoUrl = fotoUrl;
    }

    public String getNama() { return nama; }
    public int getKetinggian() { return ketinggian; }
    public String getDeskripsi() { return deskripsi; }
    public String getFotoUrl() { return fotoUrl; }

    public abstract javax.swing.JPanel panelInfo();
}
