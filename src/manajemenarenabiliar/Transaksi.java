package manajemenarenabiliar;

import java.text.NumberFormat;
import java.util.Locale;


public class Transaksi {

    // =====================================================
    // ATTRIBUTE
    // =====================================================

    // Counter digunakan untuk membuat ID transaksi otomatis.
    private static int counter = 1;

    private String idTransaksi;
    private PenyewaanMeja penyewaan;

    private double subtotal;
    private double diskon;
    private double totalBayar;

    // =====================================================
    // CONSTRUCTOR
    // Constructor dijalankan saat object Transaksi dibuat.
    // =====================================================

    public Transaksi(PenyewaanMeja penyewaan) {

        this.idTransaksi = generateIdTransaksi();
        this.penyewaan = penyewaan;

        this.subtotal = penyewaan.hitungBiaya();
        this.diskon = hitungDiskon();
        this.totalBayar = hitungTotalBayar();

    }

    // =====================================================
    // METHOD PRIVATE
    // Membuat ID transaksi otomatis.
    // Contoh :
    // TRX001
    // TRX002
    // TRX003
    // =====================================================

    private String generateIdTransaksi() {

        return String.format("TRX%03d", counter++);

    }

    // =====================================================
    // ACCESSOR (GETTER)
    // =====================================================

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public PenyewaanMeja getPenyewaan() {
        return penyewaan;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiskon() {
        return diskon;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    // =====================================================
    // METHOD
    // Menghitung diskon member.
    // Member memperoleh diskon sebesar 10%.
    // =====================================================

    public double hitungDiskon() {

        if (penyewaan.isMember()) {
            return subtotal * 0.10;
        }

        return 0;

    }

    // =====================================================
    // METHOD
    // Menghitung total pembayaran.
    // =====================================================

    public double hitungTotalBayar() {

        return subtotal - diskon;

    }

    // =====================================================
    // METHOD
    // Mengubah angka menjadi format Rupiah.
    // =====================================================

    public String formatRupiah(double nominal) {

    Locale indonesia = new Locale("id", "ID");

    NumberFormat rupiah =
            NumberFormat.getCurrencyInstance(indonesia);

    return rupiah.format(nominal);

    }

    // =====================================================
    // KONSEP OOP : POLYMORPHISM
    // METHOD OVERLOADING
    //
    // Method pertama digunakan untuk menampilkan
    // informasi transaksi standar.
    // =====================================================

    public String displayInfo() {

        return displayInfo("");

    }
    
    // =====================================================
    // KONSEP OOP : POLYMORPHISM (METHOD OVERLOADING)
    // Method ini merupakan overload dari displayInfo().
    // Apabila parameter ucapan diisi, maka ucapan tersebut
    // akan ditampilkan di bagian akhir struk.
    // =====================================================

    public String displayInfo(String ucapan) {

        String hasil = "";

        hasil += "\n========================================";
        hasil += "\n          STRUK PEMBAYARAN";
        hasil += "\n========================================";

        hasil += "\nID Transaksi : " + idTransaksi;

        // Mengambil informasi penyewaan dari object
        // PenyewaanMeja (Reguler atau VIP).
        hasil += "\n\n" + penyewaan.displayInfo();

        hasil += "\n----------------------------------------";
        hasil += "\nDiskon      : " + formatRupiah(diskon);
        hasil += "\nTotal Bayar : " + formatRupiah(totalBayar);
        hasil += "\n========================================";

        // Jika parameter ucapan tidak kosong,
        // maka tampilkan di bagian bawah struk.
        if (!ucapan.isEmpty()) {
            hasil += "\n" + ucapan;
        }

        return hasil;

    }

}