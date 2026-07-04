package manajemenarenabiliar;

public class PenyewaanVIP extends PenyewaanMeja {

    // =====================================================
    // KONSTANTA
    // Harga sewa meja VIP per jam.
    // Nilainya dibuat static final karena berlaku sama
    // untuk seluruh objek PenyewaanVIP.
    // =====================================================

    private static final double HARGA_PER_JAM = 80000;

    // =====================================================
    // KONSEP OOP : CONSTRUCTOR
    // Memanggil constructor Parent Class menggunakan super.
    // =====================================================

    public PenyewaanVIP(String namaPenyewa,
                        int nomorMeja,
                        int durasiMain,
                        boolean member) {

        super(namaPenyewa, nomorMeja, durasiMain, member);

    }

    // =====================================================
    // KONSEP OOP : POLYMORPHISM (OVERRIDING)
    // Mengganti cara menghitung biaya yang ada
    // pada Parent Class.
    // =====================================================

    @Override
    public double hitungBiaya() {

        return getDurasiMain() * HARGA_PER_JAM;

    }

    // =====================================================
    // Menampilkan informasi lengkap penyewaan VIP.
    // =====================================================

    @Override
    public String displayInfo() {

        return super.displayInfo()
                + "\nJenis Meja  : VIP"
                + "\nHarga/Jam   : Rp80.000"
                + "\nSubtotal    : Rp"
                + String.format("%,.0f", hitungBiaya());

    }

}