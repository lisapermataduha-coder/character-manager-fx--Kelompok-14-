# character-manager-fx--Kelompok-14-
# Character Manager FX v0.7 — Kelompok 14

Aplikasi desktop sederhana untuk mengelola data karakter menggunakan JavaFX dengan menerapkan pola arsitektur Model-View-Controller (MVC).

## 1. Identitas Kelompok

**Nama Proyek:** Character Manager FX  
**Versi:** 0.7  
**Kelompok:** 14  
**Mata Kuliah:** Pemrograman Berorientasi Objek

### Anggota dan Peran

| No. | Nama | NIM | GitHub | Peran |
|---|---|---|---|---|
| 1 | Inggrid Kesia Siahaan | 253303621256 | inggridkesiasiahaan | View Manager |
| 2 | Lisa Permata Duha | 253303621248 | lisapermataduha | Model Manager / Controller Manager |
|

## 2. Deskripsi Proyek

Character Manager FX merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola karakter.

Aplikasi ini memungkinkan pengguna untuk:
- Menambahkan karakter baru.
- Memilih tipe karakter.
- Menentukan level karakter.
- Menampilkan daftar karakter.
- Menghapus karakter.
- Menampilkan jumlah karakter.
- Menghitung rata-rata level karakter.
- Melakukan validasi terhadap data yang dimasukkan.

Proyek ini dikembangkan dengan menerapkan konsep Object-Oriented Programming (OOP) dan arsitektur Model-View-Controller (MVC).

## 3. Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| Java | Bahasa pemrograman |
| JavaFX 21 | Framework antarmuka pengguna |
| FXML | Mendefinisikan tampilan aplikasi |
| Maven | Manajemen dependensi dan build |
| Git | Version control |
| GitHub | Kolaborasi dan penyimpanan repository |
| Scene Builder | Desain antarmuka JavaFX |
| Visual Studio Code | Code editor |

## 4. Cara Menjalankan Aplikasi

### Persyaratan

Pastikan perangkat telah memiliki:
- JDK 21.
- Apache Maven.
- Git.
- JavaFX melalui dependensi Maven pada proyek.

### Langkah Menjalankan

1. Clone repository:

   ```bash
   git clone https://github.com/lisapermataduha-coder/character-manager-fx--Kelompok-14-.git
   ```

2. Masuk ke folder proyek:

   ```bash
   cd character-manager-fx--Kelompok-14-
   ```

3. Jalankan aplikasi:

   ```bash
   mvn javafx:run
   ```

4. Tunggu hingga aplikasi Character Manager FX terbuka.

### Build Project

Untuk melakukan pemeriksaan kompilasi:

```bash
mvn clean compile
```

## 5. Struktur Project

```text
character-manager-fx--Kelompok-14-
│
├── .github/
│   └── pull_request_template.md
│
├── docs/
│   ├── 01-kosong.png
│   ├── 02-data.png
│   ├── 03-error.png
│   └── 04-scene-builder.png
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── unpri/
│       │           └── charactermanager/
│       │               ├── MainApp.java
│       │               │
│       │               ├── controller/
│       │               │   └── CharacterController.java
│       │               │
│       │               └── model/
│       │                   ├── Character.java
│       │                   ├── CharacterManager.java
│       │                   ├── CharacterType.java
│       │                   └── ModelCheck.java
│       │
│       └── resources/
│           └── com/
│               └── unpri/
│                   └── charactermanager/
│                       └── view/
│                           └── CharacterView.fxml
│
├── .gitignore
├── CONTRACT.md
├── README.md
└── pom.xml
```

## 6. Arsitektur MVC

Proyek ini menggunakan pola arsitektur Model-View-Controller (MVC).

### Model

Model bertanggung jawab mengelola data dan aturan bisnis aplikasi.

Komponen:
- `Character.java`: menyimpan informasi karakter seperti nama, tipe, dan level.
- `CharacterType.java`: menyediakan pilihan tipe karakter.
- `CharacterManager.java`: mengelola daftar karakter, penambahan, penghapusan, validasi nama duplikat, jumlah karakter, dan rata-rata level.

### View

View bertanggung jawab menampilkan antarmuka aplikasi kepada pengguna.

Komponen:
- `CharacterView.fxml`: mendefinisikan tampilan aplikasi menggunakan FXML.
- Tampilan berisi kolom nama, pilihan tipe, kolom level, tombol Save, Reset, Delete, daftar karakter, informasi rata-rata level, dan status.

### Controller

Controller bertanggung jawab menghubungkan View dengan Model.

Komponen:
- `CharacterController.java`: menangani interaksi pengguna, proses penyimpanan, penghapusan karakter, reset form, dan pembaruan tampilan.

### Alur Kerja MVC

1. Pengguna memasukkan data melalui View.
2. Controller menerima tindakan pengguna.
3. Controller meneruskan data ke Model.
4. Model memproses data dan menjalankan validasi.
5. Controller menerima hasil pemrosesan.
6. View diperbarui sesuai hasil pemrosesan.

## 7. Dokumentasi Tampilan

Berikut merupakan dokumentasi tampilan aplikasi Character Manager FX.

### Aplikasi Kosong

Menampilkan tampilan awal aplikasi sebelum karakter ditambahkan.

![Aplikasi kosong](c:\Users\ASUS\OneDrive\Pictures\Screenshots\Screenshot 2026-12-08 110420.png)

### Aplikasi Berisi Data

Menampilkan aplikasi setelah karakter berhasil ditambahkan.

![Aplikasi berisi data](c:\Users\ASUS\OneDrive\Pictures\Screenshots\Screenshot 2026-12-08 110521.png)

### Pesan Error Validasi

Menampilkan pesan kesalahan ketika pengguna memasukkan data yang tidak sesuai aturan.

![Pesan error validasi](c:\Users\ASUS\OneDrive\Pictures\Screenshots\Screenshot 2026-12-08 111611.png)

### Scene Builder

Menampilkan desain antarmuka aplikasi melalui JavaFX Scene Builder.

![Scene Builder](docs/04-scene-builder.png)

## 8. Bukti Model Bersih

Model harus terpisah dari framework antarmuka pengguna.

Dengan demikian, package Model tidak boleh menggunakan import dari:
- `javafx.*`
- `javax.swing.*`

Pemeriksaan dapat dilakukan melalui PowerShell:

```powershell
Get-ChildItem src/main/java/com/unpri/charactermanager/model -Recurse -Filter *.java | Select-String -Pattern 'javafx|javax\.swing'
```

Hasil yang diharapkan: tidak ada hasil pencarian.

Hal ini menunjukkan bahwa bagian Model tidak bergantung pada JavaFX maupun Swing.

## 9. Tabel Pengujian

Pengujian dilakukan untuk memastikan fungsi aplikasi berjalan sesuai kebutuhan.

| No. | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Muncul pesan "Nama wajib diisi" | [Isi hasil pengujian] | Model / Controller |
| 2 | Level 0 | Muncul pesan level tidak valid | [Isi hasil pengujian] | Model / Controller |
| 3 | Level 100 | Muncul pesan level tidak valid | [Isi hasil pengujian] | Model / Controller |
| 4 | Nama valid, tipe dipilih, level 50 | Karakter berhasil ditambahkan | [Isi hasil pengujian] | Controller / Model |
| 5 | Nama karakter yang sudah digunakan | Karakter ditolak karena nama duplikat | [Isi hasil pengujian] | Model / Controller |
| 6 | Level berupa teks | Muncul pesan kesalahan input level | [Isi hasil pengujian] | Controller |
| 7 | Tombol Reset ditekan | Form kembali kosong | [Isi hasil pengujian] | Controller / View |
| 8 | Tombol Delete ditekan setelah karakter dipilih | Karakter terhapus dari daftar | [Isi hasil pengujian] | Controller / Model |
| 9 | Beberapa karakter berhasil ditambahkan | Rata-rata level diperbarui | [Isi hasil pengujian] | Model / Controller |
| 10 | Daftar karakter kosong | Rata-rata level bernilai 0 | [Isi hasil pengujian] | Model |

Keterangan: Kolom hasil nyata diisi berdasarkan pengujian aplikasi yang benar-benar dilakukan.

## 10. Kolaborasi Git dan GitHub

Pengembangan proyek dilakukan secara kolaboratif menggunakan Git dan GitHub.

Setiap anggota mengerjakan bagian sesuai pembagian tugas melalui branch masing-masing.

### Alur Kolaborasi

1. Anggota membuat atau menggunakan branch sesuai peran.
2. Melakukan perubahan pada bagian yang menjadi tanggung jawabnya.
3. Melakukan commit terhadap perubahan.
4. Push branch ke GitHub.
5. Membuat Pull Request (PR) menuju branch `main`.
6. Anggota lain melakukan review.
7. Perubahan diperbaiki jika terdapat masukan.
8. PR di-merge setelah memenuhi persyaratan review.

### Riwayat Pull Request

| No. | Anggota | Judul Pull Request | Review Oleh | Status |
|---|---|---|---|---|
| 1 | Inggrid | [add CharacterView FXML layout- #2] | [Nama reviewer] | Merged |
| 2 | Inggrid | [Judul PR kedua] | [Nama reviewer] | [Status] |
| 3 | Lisa | [Judul PR pertama] | [Nama reviewer] | [Status] |
| 4 | Lisa | [Judul PR kedua] | [Nama reviewer] | [Status] |

Tautan repository:

https://github.com/lisapermataduha-coder/character-manager-fx--Kelompok-14-

## 11. Pembagian Tugas

| Anggota | Peran | Tanggung Jawab |
|---|---|---|
| Inggrid Kesia Siahaan | View Manager | Membuat dan mengelola tampilan aplikasi menggunakan FXML serta memastikan komponen View sesuai dengan Controller. |
| Lisa Permata Duha | Model Manager / Controller Manager | Mengelola struktur data, aturan bisnis, validasi, dan penghubung antara Model dengan View. |
| [Nama anggota ketiga] | [Peran] | [Tanggung jawab] |

## 12. Analisis Individu

Setiap anggota menyusun analisis individu sesuai ketentuan tugas pada Google Docs, khususnya Bagian E AP22.

### Dokumen Analisis Anggota

1. **Inggrid Kesia Siahaan**

   [https://docs.google.com/document/d/1VNtYhs6aIUmrZxZxXLx_5JFBfhMpXGoP-PAOZw_rJLg/edit?usp=sharing]

2. **Lisa Permata Duha**

   [https://docs.google.com/document/d/1vKpg1pEoaOmzoWjOujOac3Of2YqfWitiXQC5ylDb0yA/edit?usp=sharing]



## 13. Kesimpulan

Proyek Character Manager FX merupakan implementasi aplikasi desktop berbasis JavaFX dengan menerapkan konsep OOP dan arsitektur MVC.

Melalui proyek ini, anggota kelompok mempraktikkan pengelolaan data menggunakan Java, pembuatan antarmuka menggunakan FXML, pemisahan tanggung jawab Model, View, dan Controller, serta kolaborasi pengembangan perangkat lunak menggunakan Git dan GitHub.

Proyek ini diharapkan dapat menjadi penerapan konsep pemrograman berorientasi objek dan kerja sama tim dalam pengembangan aplikasi desktop.