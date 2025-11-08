/**
 * Kelas HitungPesanan digunakan untuk menghitung total harga makanan
 * termasuk pajak makan di tempat. Program ini merupakan contoh dokumentasi
 * JavaDocs yang mengikuti prinsip Clean Code.
 *
 * <p>Langkah perhitungan:
 * <ol>
 *     <li>Menjumlahkan total harga pesanan.</li>
 *     <li>Menambahkan pajak makan di tempat sebesar 10%.</li>
 * </ol>
 *
 * @author ASUS
 * @version 1.1
 */
public class DokumentasiJavadocs {

    /** Besaran pajak makan di tempat (10%). */
    private static final double PAJAK_MAKAN_DITEMPAT = 0.1;

    /**
     * Menghitung total harga dari beberapa item makanan.
     *
     * @param harga1 harga makanan pertama
     * @param harga2 harga makanan kedua
     * @return total harga sebelum pajak
     */
    public static double hitungTotalSebelumPajak(double harga1, double harga2) {
        return harga1 + harga2;
    }

    /**
     * Menghitung total bayar setelah menambahkan pajak makan di tempat.
     *
     * @param totalSebelumPajak total harga sebelum pajak
     * @return total bayar setelah pajak
     */
    public static double hitungTotalSetelahPajak(double totalSebelumPajak) {
        return totalSebelumPajak + (totalSebelumPajak * PAJAK_MAKAN_DITEMPAT);
    }

    /**
     * Menjalankan program utama untuk menampilkan hasil perhitungan.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        double hargaNasiGoreng = 25000;
        double hargaAyamGeprek = 20000;

        double totalSebelumPajak = hitungTotalSebelumPajak(hargaNasiGoreng, hargaAyamGeprek);
        double totalSetelahPajak = hitungTotalSetelahPajak(totalSebelumPajak);

        System.out.println("=== Struk Pembayaran ===");
        System.out.printf("Nasi Goreng : Rp %.0f%n", hargaNasiGoreng);
        System.out.printf("Ayam Geprek : Rp %.0f%n", hargaAyamGeprek);
        System.out.println("----------------------------");
        System.out.printf("Total Sebelum Pajak : Rp %.0f%n", totalSebelumPajak);
        System.out.printf("Total Setelah Pajak (10%%) : Rp %.0f%n", totalSetelahPajak);
    }
}
