# Asclepius 🩺 - Skin Cancer Image Classification

Aplikasi Android cerdas yang dirancang untuk mendeteksi dan mengklasifikasikan risiko kanker kulit melalui gambar menggunakan teknologi Machine Learning. Selain fitur deteksi, aplikasi ini juga menyajikan berita kesehatan terkini dan menyimpan riwayat hasil analisis untuk referensi pengguna.

## ✨ Fitur Utama

- **Analisis Gambar (Image Classification)**: Memprediksi risiko kanker kulit dari gambar galeri menggunakan model TensorFlow Lite dengan menyertakan tingkat akurasi (*confidence score*).
- **Berita Kesehatan Terkini (Health News)**: Menampilkan daftar artikel dan berita kesehatan terbaru langsung dari sumber terpercaya melalui integrasi REST API.
- **Riwayat Deteksi (History)**: Menyimpan semua hasil deteksi gambar secara permanen di perangkat (lokal) agar pengguna dapat melihat riwayat pengecekan sebelumnya.
- **Modern & Responsive UI**: Dilengkapi fitur *Bottom Navigation* yang mulus serta *shimmer loading effect* untuk pengalaman pengguna yang lebih baik.

## 🛠️ Teknologi yang Digunakan

- **Kotlin**: Bahasa pemrograman utama.
- **TensorFlow Lite (TFLite)**: *Framework* Machine Learning untuk menjalankan inferensi model klasifikasi secara langsung (*on-device*).
- **Room Database**: *Persistence library* SQLite untuk menyimpan data riwayat deteksi secara lokal.
- **Retrofit & OkHttp**: *Library networking* untuk melakukan *request* API berita secara asinkronus.
- **Coroutines & LiveData/Flow**: Untuk menangani proses *background* dan pembaruan UI secara reaktif.
- **Android Architecture Components**: Mengimplementasikan arsitektur MVVM (Model-View-ViewModel) dan Repository Pattern.
- **ViewBinding & Navigation Component**: Mempermudah interaksi UI dan mengelola perpindahan antar *fragment*/*activity*.

## 💡 Pelajaran Penting (Key Takeaways)

1. **Integrasi On-Device Machine Learning**: Mempelajari secara praktik cara memuat (`cancer_classification.tflite`), memproses input *bitmap* gambar, dan menjalankan inferensi ML di Android menggunakan pustaka TensorFlow Lite Support tanpa bergantung pada server internet.
2. **Penerapan Arsitektur MVVM & Repository**: Memisahkan dengan tegas *business logic*, pengambilan data (dari API atau Database), dan UI. ViewModel memastikan data hasil klasifikasi dan berita aman meskipun terjadi *configuration change* (misal rotasi layar).
3. **Membangun Local Storage dengan Room**: Memahami implementasi operasi database (CRUD) via Room DAO (`HistoryDao`), merancang `Entity`, dan menghubungkannya ke antarmuka aplikasi.
4. **Networking yang Responsif**: Praktik memuat data dari REST API (`ApiService.kt`) ke dalam `RecyclerView`, termasuk penanganan state *Loading*, *Success*, dan *Error* secara efisien.

## 🚀 Cara Setup

1. *Clone* repository ini ke *local environment* Anda:
   ```bash
   git clone <URL_REPOSITORY_ANDA>
   ```
2. Buka *folder* proyek ini menggunakan **Android Studio**.
3. Tunggu hingga proses *Gradle Sync* dan indeksasi selesai.
4. *(Opsional)* Jika API berita (`ApiConfig.kt`) membutuhkan API Key, pastikan Anda menambahkannya sesuai instruksi di kode atau `local.properties`.
5. Tekan tombol **Run** (`Shift + F10`) untuk menjalankan aplikasi di Emulator atau *Physical Device* Anda.

## 📸 Screenshots

| Tampilan 1 | Tampilan 2 | Tampilan 3 |
| :---: | :---: | :---: |
| <img src="assets/img.png" width="250"> | <img src="assets/img_1.png" width="250"> | <img src="assets/img_2.png" width="250"> |

| Tampilan 4 | Tampilan 5 | Tampilan 6 |
| :---: | :---: | :---: |
| <img src="assets/img_3.png" width="250"> | <img src="assets/img_4.png" width="250"> | <img src="assets/img_5.png" width="250"> |

---
*Dibuat untuk Submission Belajar Pengembangan Aplikasi Android Intermediate / Machine Learning di Android.*
