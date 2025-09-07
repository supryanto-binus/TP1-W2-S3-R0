public class Barang {
    private String nama;
    private int jumlahStok;
    private double harga;
    
    public Barang(String nama, int jumlahStok, double harga) {
        this.nama = nama;
        this.jumlahStok = jumlahStok;
        this.harga = harga;
    }
    
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public int getJumlahStok() {
        return jumlahStok;
    }
    
    public void setJumlahStok(int jumlahStok) {
        this.jumlahStok = jumlahStok;
    }
    
    
    public double getHarga() {
        return harga;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    

}
