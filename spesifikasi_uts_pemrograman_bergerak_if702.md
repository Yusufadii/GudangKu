# UJIAN TENGAH SEMESTER (UTS) - PEMROGRAMAN BERGERAK

## Informasi Umum
- **Institusi:** Universitas Siber Asia (UNSIA) - Yayasan Memajukan Ilmu dan Kebudayaan
- **Semester:** Ganjil Tahun Ajaran 2026/2027
- **Mata Kuliah / Kode:** Pemrograman Bergerak / IF702
- **Program Studi:** PJJ Informatika
- **Waktu Pelaksanaan:** 7 s/d 20 Desember 2026
- **Dosen Pengampu:** Andi Asvin Mahersatillah Suradi, S.Kom., M.T.
- **Sifat Ujian:** Mandiri - Case Study

---

## Deskripsi Tugas Utama
Buatlah sebuah **Aplikasi Android sederhana** dengan **studi kasus masing-masing** yang di dalamnya memiliki **4 Activity** utama:
1. `SplashScreenActivity`
2. `LoginActivity`
3. `RegisterActivity`
4. `DashboardActivity`

---

## Spesifikasi Fungsional & UI (Berdasarkan Mockup & Soal)

### 1. SplashScreen Activity (Bobot: 10%)
- **Fungsi:** Menampilkan layar pembuka saat aplikasi pertama kali dijalankan selama **3 detik** sebelum berpindah otomatis ke `LoginActivity`.
- **Referensi Tampilan (Mockup):**
  - Logo / Ikon aplikasi di bagian tengah atas.
  - Judul Aplikasi (Contoh: `INFO KAMPUS`).
  - Subjudul / Tagline (Contoh: *Informasi Terlengkap untuk Mahasiswa* & *Membangun Masa Depan Bersama*).
  - Indikator loading / teks `Memuat...` di bagian bawah.

### 2. Login & Register Activity (Bobot: 10%)
- **Navigasi Antar Halaman:**
  - Di `LoginActivity`, terdapat tautan/teks klik untuk menuju ke `RegisterActivity` (Contoh: *"Belum punya akun? Buat disini"*).
  - Di `RegisterActivity`, terdapat tautan/teks klik untuk kembali ke `LoginActivity` (Contoh: *"Sudah punya akun? Masuk disini"*).
- **Perilaku Halaman Register:**
  - Memiliki form input yang mirip dengan Login (Username, Password dengan *toggle visibility*, Status Spinner, tombol `Register`, dan tombol `Reset`).
  - **Catatan Penting:** Untuk halaman `Register`, **tidak memiliki aksi/logika apapun** jika tombol `Register` diklik (hanya UI/tampilan saja).

### 3. Logika Input & Autentikasi Login (Bobot: 15%)
- **Komponen Input pada `LoginActivity`:**
  1. **Username:** `EditText` (Contoh placeholder: *Masukkan username*).
  2. **Password:** `EditText` dengan ikon mata (*toggle show/hide password*).
  3. **Status:** `Spinner` (Dropdown) yang memiliki **2 item pilihan**:
     - `Admin`
     - `User`
  4. **Tombol Aksi:**
     - `Login`: Memvalidasi kredensial (username & password hardcoded/ditentukan sendiri) dan mengirim data pengguna beserta status ke `DashboardActivity`.
     - `Reset`: Mengosongkan/mengatur ulang semua field input.
- **Hak Akses (Role-Based Access):**
  - Jika login sebagai **Admin**, maka **semua fitur** yang ada di halaman Dashboard dapat diakses (*Akses Penuh*).
  - Jika login sebagai **User**, maka hanya **sebagian fitur** saja yang dapat diakses (*Akses Terbatas*).

### 4. Dashboard Activity & Bottom Navigation (Bobot: 60%)
- **Informasi Pengguna (Header/Card):**
  - Menampilkan pesan sambutan beserta **Nama Pengguna** yang berhasil login (Contoh: *"Selamat datang, Andi Pratama"*).
  - Menampilkan **Status/Role** pengguna yang login (`Admin` dengan badge *Akses Penuh* atau `User` dengan badge *Akses Terbatas*).
  - Card **Informasi Akses** yang menjelaskan hak akses sesuai role.
- **Konten Fitur Berdasarkan Role (Referensi Mockup):**
  - **Tampilan Admin:** Menampilkan seluruh menu grid fitur (Contoh: *Kelola Pengguna, Data Master, Laporan, Pengaturan, Notifikasi, Bantuan*) + banner catatan hak akses.
  - **Tampilan User:** Menampilkan menu grid fitur yang dibatasi (Contoh: *Beranda, Pengumuman, Profil*) + banner informasi *"Fitur Lainnya Dibatasi"*.
- **Navigasi Bawah (Bottom Navigation Bar):**
  - Wajib membuat **3 menu bottom menggunakan `Fragment`** (Contoh: *Menu 1 / Home, Menu 2 / Aktivitas, Menu 3 / Profil*).
  - Isi dari ketiga Fragment tersebut disesuaikan dengan studi kasus masing-masing.

### 5. Fitur Logout (Bobot: 5%)
- Pada halaman `DashboardActivity` (di bagian pojok kanan atas pada mockup), sediakan tombol **Logout**.
- Ketika diklik, pengguna akan keluar dari sesi dan diarahkan kembali ke `LoginActivity`.

---

## Aturan Pengerjaan & Pengumpulan (Deliverables)
1. **Orisinalitas:** Dikerjakan mandiri. Dilarang copy-paste/plagiat (pengecekan meta file & history file; jika terbukti plagiat nilai = 0).
2. **Format Pengumpulan:**
   - File dokumen jawaban disimpan dalam format **`.PDF`** dengan penamaan: `NAMA(spasi)NIM.pdf`.
   - Diunggah ke LMS (atau gunakan link Google Drive/GitHub/Cloud dengan akses publik/*open access* jika ukuran file melebihi batas LMS).
3. **Isi Lembar Jawaban:**
   - **Identitas Lengkap** mahasiswa.
   - **Source Code** lengkap (dapat dilampirkan atau disertakan link repository GitHub/Drive).
   - **Screenshot Output Program** dari setiap halaman dan skenario (SplashScreen, Register, Login, Dashboard Admin, Dashboard User, serta masing-masing Fragment).
   - **Link Video Presentasi:** Video rekaman wajah (*facecam*) yang menjelaskan aplikasi yang telah dibuat (penjelasan source code & demo fungsionalitas program), diunggah ke YouTube/media online lainnya.