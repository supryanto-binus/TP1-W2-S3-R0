import java.util.Scanner;

public class Main {
    private static final int KAPASITAS_INVENTARIS = 10;
    private static Barang[] inventaris = new Barang[KAPASITAS_INVENTARIS];
    private static int jumlahBarang = 0;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        inisialisasiBarang();
        tampilkanMenu();
    }
    
    private static void inisialisasiBarang() {
        tambahBarangTanpaOutput("Pensil", 50, 200);
        tambahBarangTanpaOutput("Buku", 30, 15000);
        tambahBarangTanpaOutput("Penghapus", 20, 500);
    }
    
    private static void tambahBarang(String nama, int jumlahStok, double harga) {
        if (jumlahBarang < KAPASITAS_INVENTARIS) {
            inventaris[jumlahBarang] = new Barang(nama, jumlahStok, harga);
            jumlahBarang++;
            System.out.println("Berhasil menambahkan: " + nama);
        } else {
            System.out.println("GAGAL! Inventaris penuh (" + KAPASITAS_INVENTARIS + "/" + KAPASITAS_INVENTARIS + "). Tidak dapat menambahkan: " + nama);
        }
    }
    
    private static void tampilkanMenu() {
        int pilihan;
        do {
            System.out.println("\n=== SISTEM INVENTARIS TOKO ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Tampilkan Inventaris");
            System.out.println("3. Cari Barang");
            System.out.println("4. Hapus Barang");
            System.out.println("5. Update Stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine();
            
            switch (pilihan) {
                case 1:
                    menuTambahBarang();
                    break;
                case 2:
                    tampilkanInventaris();
                    break;
                case 3:
                    menuCariBarang();
                    break;
                case 4:
                    menuHapusBarang();
                    break;
                case 5:
                    menuUpdateStok();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }
    
    private static void menuTambahBarang() {
        System.out.print("Nama barang: ");
        String nama = scanner.nextLine();
        System.out.print("Jumlah stok: ");
        int stok = scanner.nextInt();
        System.out.print("Harga: ");
        double harga = scanner.nextDouble();
        scanner.nextLine();
        
        tambahBarang(nama, stok, harga);
    }
    
    private static void menuCariBarang() {
        System.out.print("Masukkan nama barang yang dicari: ");
        String nama = scanner.nextLine();
        
        for (int i = 0; i < jumlahBarang; i++) {
            if (inventaris[i].getNama().toLowerCase().contains(nama.toLowerCase())) {
                System.out.println("\nBarang ditemukan:");
                System.out.println((i + 1) + ". Nama: " + inventaris[i].getNama() + 
                    ", Jumlah Stok: " + inventaris[i].getJumlahStok() + 
                    ", Harga: " + (int)inventaris[i].getHarga());
                return;
            }
        }
        System.out.println("Barang tidak ditemukan!");
    }
    
    private static void menuHapusBarang() {
        tampilkanInventaris();
        System.out.print("Masukkan nomor barang yang akan dihapus: ");
        int nomor = scanner.nextInt();
        scanner.nextLine();
        
        if (nomor > 0 && nomor <= jumlahBarang) {
            String namaBarang = inventaris[nomor - 1].getNama();
            for (int i = nomor - 1; i < jumlahBarang - 1; i++) {
                inventaris[i] = inventaris[i + 1];
            }
            jumlahBarang--;
            System.out.println("Berhasil menghapus: " + namaBarang);
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }
    
    private static void menuUpdateStok() {
        tampilkanInventaris();
        System.out.print("Masukkan nomor barang yang akan diupdate: ");
        int nomor = scanner.nextInt();
        System.out.print("Stok baru: ");
        int stokBaru = scanner.nextInt();
        scanner.nextLine();
        
        if (nomor > 0 && nomor <= jumlahBarang) {
            inventaris[nomor - 1].setJumlahStok(stokBaru);
            System.out.println("Berhasil update stok " + inventaris[nomor - 1].getNama() + " menjadi " + stokBaru);
        } else {
            System.out.println("Nomor barang tidak valid!");
        }
    }
    
    private static void tambahBarangTanpaOutput(String nama, int jumlahStok, double harga) {
        if (jumlahBarang < KAPASITAS_INVENTARIS) {
            inventaris[jumlahBarang] = new Barang(nama, jumlahStok, harga);
            jumlahBarang++;
        }
    }
    
    private static void tampilkanInventaris() {
        if (jumlahBarang == 0) {
            System.out.println("Inventaris kosong!");
            return;
        }
        
        System.out.println("\n=== INVENTARIS TOKO ===");
        System.out.println("Total barang: " + jumlahBarang + "/" + KAPASITAS_INVENTARIS);
        for (int i = 0; i < jumlahBarang; i++) {
            System.out.println((i + 1) + ". Nama: " + inventaris[i].getNama() + 
                ", Jumlah Stok: " + inventaris[i].getJumlahStok() + 
                ", Harga: " + (int)inventaris[i].getHarga());
        }
    }
}
