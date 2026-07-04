package manajemenarenabiliar;

public class PenyewaanMeja {

    // =====================================================
    // KONSEP OOP : ENCAPSULATION
    // Semua atribut dibuat private agar tidak dapat
    // diakses secara langsung dari luar class.
    // =====================================================

    private String namaPenyewa;
    private int nomorMeja;
    private int durasiMain;
    private boolean member;

    // =====================================================
    // KONSEP OOP : CONSTRUCTOR
    // Constructor akan dijalankan secara otomatis ketika
    // object pertama kali dibuat.
    // =====================================================

    public PenyewaanMeja(String namaPenyewa,
                         int nomorMeja,
                         int durasiMain,
                         boolean member) {

        this.namaPenyewa = namaPenyewa;
        this.nomorMeja = nomorMeja;
        this.durasiMain = durasiMain;
        this.member = member;

    }

    // =====================================================
    // KONSEP OOP : ACCESSOR (GETTER)
    // Method Getter digunakan untuk mengambil nilai
    // dari setiap atribut.
    // =====================================================

    public String getNamaPenyewa() {
        return namaPenyewa;
    }

    public int getNomorMeja() {
        return nomorMeja;
    }

    public int getDurasiMain() {
        return durasiMain;
    }

    public boolean isMember() {
        return member;
    }

    // =====================================================
    // KONSEP OOP : MUTATOR (SETTER)
    // Method Setter digunakan untuk mengubah nilai
    // atribut apabila diperlukan.
    // =====================================================

    public void setNamaPenyewa(String namaPenyewa) {
        this.namaPenyewa = namaPenyewa;
    }

    public void setNomorMeja(int nomorMeja) {
        this.nomorMeja = nomorMeja;
    }

    public void setDurasiMain(int durasiMain) {
        this.durasiMain = durasiMain;
    }

    public void setMember(boolean member) {
        this.member = member;
    }

    // =====================================================
    // KONSEP OOP : POLYMORPHISM (Persiapan Override)
    // Method ini menjadi dasar perhitungan biaya.
    // Nantinya class PenyewaanReguler dan
    // PenyewaanVIP akan mengganti isi method ini
    // menggunakan konsep Method Overriding.
    // =====================================================

    public double hitungBiaya() {
        return 0;
    }

    // =====================================================
    // Method untuk menampilkan informasi dasar penyewaan.
    // Method ini juga akan dioverride oleh child class
    // agar informasi yang ditampilkan lebih lengkap.
    // =====================================================

    public String displayInfo() {

        return "Nama Penyewa : " + namaPenyewa +
               "\nNomor Meja  : " + nomorMeja +
               "\nDurasi Main : " + durasiMain + " Jam" +
               "\nMember      : " + (member ? "Ya" : "Tidak");

    }

}