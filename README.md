# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi pengelolaan penyewaan meja biliar menggunakan Java sebagai tugas akhir mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi **CueMaster - Billiard Arena Management System** merupakan aplikasi berbasis console yang digunakan untuk mengelola transaksi penyewaan meja biliar. Program menerima input berupa nama penyewa, nomor meja, durasi bermain, status member, serta jenis meja (Reguler atau VIP). Setelah data dimasukkan, program akan menghitung subtotal biaya penyewaan, diskon untuk member, total pembayaran, serta menyimpan seluruh transaksi ke dalam array agar dapat ditampilkan kembali.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam Pemrograman Berorientasi Objek (Object Oriented Programming/OOP), seperti Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Polymorphism (Method Overloading dan Method Overriding), Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.

---

# Penjelasan Kode

## 1. Class

Class merupakan blueprint atau cetakan dalam pembuatan object. Pada project ini terdapat lima class yaitu `PenyewaanMeja`, `PenyewaanReguler`, `PenyewaanVIP`, `Transaksi`, dan `CueMaster`.

```java
public class PenyewaanMeja {

}

public class PenyewaanReguler extends PenyewaanMeja {

}

public class PenyewaanVIP extends PenyewaanMeja {

}

public class Transaksi {

}

public class CueMaster {

}
```

---

## 2. Object

Object merupakan hasil pembuatan dari sebuah class.

Pada project ini object dibuat ketika pengguna memilih jenis meja dan saat transaksi dibuat.

```java
PenyewaanMeja penyewaan;

penyewaan = new PenyewaanVIP(
        nama,
        nomorMeja,
        durasi,
        member
);

Transaksi transaksi = new Transaksi(penyewaan);
```

---

## 3. Atribut

Atribut merupakan variabel yang dimiliki oleh sebuah class.

```java
private String namaPenyewa;
private int nomorMeja;
private int durasiMain;
private boolean member;
```

---

## 4. Constructor

Constructor dijalankan secara otomatis ketika object dibuat.

```java
public PenyewaanMeja(String namaPenyewa,
                     int nomorMeja,
                     int durasiMain,
                     boolean member){

    this.namaPenyewa = namaPenyewa;
    this.nomorMeja = nomorMeja;
    this.durasiMain = durasiMain;
    this.member = member;

}
```

---

## 5. Mutator

Mutator (Setter) digunakan untuk mengubah nilai atribut.

```java
public void setNamaPenyewa(String namaPenyewa){
    this.namaPenyewa = namaPenyewa;
}

public void setNomorMeja(int nomorMeja){
    this.nomorMeja = nomorMeja;
}
```

---

## 6. Accessor

Accessor (Getter) digunakan untuk mengambil nilai atribut.

```java
public String getNamaPenyewa(){
    return namaPenyewa;
}

public int getNomorMeja(){
    return nomorMeja;
}
```

---

## 7. Encapsulation

Encapsulation diterapkan dengan membuat seluruh atribut menjadi private sehingga hanya dapat diakses menggunakan Getter dan Setter.

```java
private String namaPenyewa;
private int nomorMeja;
private int durasiMain;
private boolean member;
```

---

## 8. Inheritance

Inheritance diterapkan pada class `PenyewaanReguler` dan `PenyewaanVIP` yang mewarisi class `PenyewaanMeja`.

```java
public class PenyewaanReguler extends PenyewaanMeja{

}

public class PenyewaanVIP extends PenyewaanMeja{

}
```

---

## 9. Polymorphism

Project ini menggunakan dua bentuk polymorphism yaitu Method Overriding dan Method Overloading.

### Overriding

Method `hitungBiaya()` dan `displayInfo()` dioverride oleh class `PenyewaanReguler` dan `PenyewaanVIP`.

```java
@Override
public double hitungBiaya(){
    return getDurasiMain() * HARGA_PER_JAM;
}

@Override
public String displayInfo(){
    return super.displayInfo();
}
```

### Overloading

Method `displayInfo()` pada class `Transaksi` memiliki dua versi.

```java
public String displayInfo(){

}

public String displayInfo(String ucapan){

}
```

---

## 10. Seleksi

Seleksi digunakan menggunakan percabangan `if-else`.

```java
if (jenis == 1){

    penyewaan = new PenyewaanReguler(
            nama,
            nomorMeja,
            durasi,
            member
    );

}else if(jenis == 2){

    penyewaan = new PenyewaanVIP(
            nama,
            nomorMeja,
            durasi,
            member
    );

}
```

---

## 11. Perulangan

Perulangan digunakan agar menu terus ditampilkan hingga pengguna memilih keluar.

```java
do{

    // Menu Program

}while(true);
```

---

## 12. Input Output Sederhana

Program menggunakan class Scanner untuk menerima input dan System.out.println() untuk menampilkan informasi.

```java
Scanner input = new Scanner(System.in);

System.out.print("Nama Penyewa : ");
String nama = input.nextLine();

System.out.println(transaksi.displayInfo());
```

---

## 13. Array

Array digunakan untuk menyimpan seluruh data transaksi.

```java
Transaksi[] daftarTransaksi = new Transaksi[100];
```

---

## 14. Error Handling

Error Handling menggunakan try-catch untuk menangani kesalahan input.

```java
try{

    pilihan = input.nextInt();

}catch(InputMismatchException e){

    System.out.println("Input harus berupa angka!");

}
```

---

# Usulan Nilai

| No | Materi | Nilai |
| :-: | ---------------- | :----: |
| 1 | Class | 5 |
| 2 | Object | 5 |
| 3 | Atribut | 5 |
| 4 | Constructor | 5 |
| 5 | Mutator | 5 |
| 6 | Accessor | 5 |
| 7 | Encapsulation | 5 |
| 8 | Inheritance | 5 |
| 9 | Polymorphism | 10 |
| 10 | Seleksi | 5 |
| 11 | Perulangan | 5 |
| 12 | IO Sederhana | 10 |
| 13 | Array | 15 |
| 14 | Error Handling | 15 |
| | **TOTAL** | **100** |

---

# Pembuat

Nama : Muhammad Ariel Saputra

NPM : 2410010133

Project : **CueMaster - Billiard Arena Management System**