package manajemenarenabiliar;

public class PenyewaanReguler extends PenyewaanMeja {

    // =====================================================
    // KONSTANTA
    // Harga sewa meja Reguler per jam.
    // Keyword final digunakan karena nilainya tetap
    // dan tidak boleh diubah.
    // =====================================================

    private static final double HARGA_PER_JAM = 50000;

    // =====================================================
    // KONSEP OOP : CONSTRUCTOR
    // Constructor ini akan memanggil constructor
    // milik Parent Class menggunakan keyword super.
    // =====================================================

    public PenyewaanReguler(String namaPenyewa,
                            int nomorMeja,
                            int durasiMain,
                            boolean member) {

        super(namaPenyewa, nomorMeja, durasiMain, member);

    }

    // =====================================================
    // KONSEP OOP : POLYMORPHISM
    // Method ini melakukan Override terhadap
    // method hitungBiaya() pada Parent Class.
    // =====================================================

    @Override
    public double hitungBiaya() {

        return getDurasiMain() * HARGA_PER_JAM;

    }

    // =====================================================
    // Method ini juga dioverride agar informasi yang
    // ditampilkan lebih lengkap.
    // =====================================================

    @Override
    public String displayInfo() {

        return super.displayInfo() +
                "\nJenis Meja  : Reguler" +
                "\nHarga/Jam   : Rp50.000" +
                "\nSubtotal    : Rp" + String.format("%,.0f", hitungBiaya());

    }

}