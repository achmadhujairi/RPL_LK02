import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Barang {
    private String nama;
    private int harga;
    private int jumlah;

    public Barang(String nama, int harga, int jumlah) {
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getSubtotal() {
        return harga * jumlah;
    }
}

class Transaksi {
    private List<Barang> daftarBarang;

    public Transaksi() {
        daftarBarang = new ArrayList<>();
    }

    public void tambahBarang(String nama, int harga, int jumlah) {
        Barang barang = new Barang(nama, harga, jumlah);
        daftarBarang.add(barang);
    }

    public int hitungTotal() {
        int total = 0;
        for (Barang barang : daftarBarang) {
            total += barang.getSubtotal();
        }
        return total;
    }

    public void cetakStruk() {
        System.out.println("\n===== STRUK BELANJA =====");
        System.out.printf("%-3s %-15s %-8s %-8s %-10s\n", "No", "Nama", "Harga", "Jumlah", "Subtotal");
        for (int i = 0; i < daftarBarang.size(); i++) {
            Barang b = daftarBarang.get(i);
            System.out.printf("%-3d %-15s Rp%-7d %-8d Rp%-10d\n",
                    i + 1, b.getNama(), b.getHarga(), b.getJumlah(), b.getSubtotal());
        }
        System.out.println("------------------------------");
        System.out.println("TOTAL: Rp" + hitungTotal());
    }
}

public class Kasir {
    public static void main(String[] args) {
        Transaksi transaksi = new Transaksi();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM KASIR SEDERHANA ===");

        while (true) {
            System.out.print("\nMasukkan nama barang (kosong untuk selesai): ");
            String nama = scanner.nextLine();
            if (nama.isEmpty()) break;

            int harga = inputAngka(scanner, "Masukkan harga barang: ");
            int jumlah = inputAngka(scanner, "Masukkan jumlah yang dibeli: ");

            transaksi.tambahBarang(nama, harga, jumlah);
        }

        transaksi.cetakStruk();
    }

    private static int inputAngka(Scanner scanner, String prompt) {
        int nilai = 0;
        while (true) {
            System.out.print(prompt);
            try {
                nilai = Integer.parseInt(scanner.nextLine());
                if (nilai < 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka positif. Ulangi.");
            }
        }
        return nilai;
    }
}