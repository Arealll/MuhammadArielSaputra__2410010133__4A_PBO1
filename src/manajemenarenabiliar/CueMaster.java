package manajemenarenabiliar;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CueMaster {

    public static void main(String[] args) {

        // =====================================================
        // KONSEP OOP : OBJECT
        // Membuat object Scanner untuk menerima input user.
        // =====================================================

        Scanner input = new Scanner(System.in);

        // =====================================================
        // KONSEP OOP : ARRAY
        // Array digunakan untuk menyimpan seluruh transaksi.
        // =====================================================

        final int MAKS_TRANSAKSI = 100;
        Transaksi[] daftarTransaksi = new Transaksi[MAKS_TRANSAKSI];

        int jumlahTransaksi = 0;
        int pilihan;

        // =====================================================
        // KONSEP OOP : PERULANGAN
        // Menu akan terus tampil sampai user memilih Keluar.
        // =====================================================

        do {

            System.out.println("\n========================================");
            System.out.println("                CUEMASTER");
            System.out.println("     BILLIARD ARENA MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Tambah Penyewaan");
            System.out.println("2. Lihat Semua Transaksi");
            System.out.println("3. Keluar");
            System.out.println("========================================");

            try {

                System.out.print("Pilih Menu : ");
                pilihan = input.nextInt();
                input.nextLine();

                // =====================================================
                // KONSEP OOP : SELEKSI (SWITCH)
                // =====================================================

                switch (pilihan) {

                    case 1:

                        System.out.println("\n===== TAMBAH PENYEWAAN =====");

                        System.out.print("Nama Penyewa : ");
                        String nama = input.nextLine();

                        System.out.print("Nomor Meja : ");
                        int nomorMeja = input.nextInt();

                        System.out.print("Durasi Main (Jam) : ");
                        int durasi = input.nextInt();
                        input.nextLine();

                        if (durasi <= 0) {
                            System.out.println("Durasi harus lebih dari 0 jam!");
                            break;
                        }

                        System.out.print("Apakah Member? (Y/T) : ");
                        char jawab = Character.toUpperCase(input.next().charAt(0));

                        boolean member = (jawab == 'Y');

                        System.out.println("\nJenis Meja");
                        System.out.println("1. Reguler");
                        System.out.println("2. VIP");

                        System.out.print("Pilih Jenis Meja : ");
                        int jenis = input.nextInt();
                        input.nextLine();

                        // Object parent
                        PenyewaanMeja penyewaan;

                        // =====================================================
                        // KONSEP OOP :
                        // POLYMORPHISM + INHERITANCE
                        // =====================================================

                        if (jenis == 1) {

                            penyewaan = new PenyewaanReguler(
                                    nama,
                                    nomorMeja,
                                    durasi,
                                    member
                            );

                        } else if (jenis == 2) {

                            penyewaan = new PenyewaanVIP(
                                    nama,
                                    nomorMeja,
                                    durasi,
                                    member
                            );

                        } else {

                            System.out.println("Jenis meja tidak tersedia.");
                            break;

                        }

                        // Membuat object transaksi
                        Transaksi transaksi = new Transaksi(penyewaan);

                        // Menyimpan ke array
                        daftarTransaksi[jumlahTransaksi] = transaksi;
                        jumlahTransaksi++;

                        System.out.println("\nTransaksi berhasil disimpan!");

                        System.out.println(
                                transaksi.displayInfo(
                                        "Terima kasih telah berkunjung ke CueMaster."
                                )
                        );

                        break;
                        
                    case 2:

                        System.out.println("\n===== DAFTAR TRANSAKSI =====");

                        if (jumlahTransaksi == 0) {
                            System.out.println("Belum ada transaksi.");
                        } else {

                            for (int i = 0; i < jumlahTransaksi; i++) {

                                System.out.println(
                                        "\nTransaksi ke-" + (i + 1)
                                );

                                System.out.println(
                                        daftarTransaksi[i].displayInfo()
                                );

                                System.out.println("----------------------------------");
                            }
                        }

                        break;

                    case 3:

                        System.out.println("\nTerima kasih telah berkunjung ke CueMaster!");
                        System.exit(0);

                        break;

                    default:

                        System.out.println("Pilihan tidak tersedia!");

                }

            } catch (InputMismatchException e) {

                System.out.println("Input harus berupa angka!");
                input.nextLine();

            }

        } while (true);

    }

}