# MyNote 📝

**MyNote** adalah aplikasi catatan sederhana berbasis Android yang dirancang dengan antarmuka modern menggunakan Jetpack Compose. Aplikasi ini memungkinkan pengguna untuk mencatat ide, tugas, atau informasi penting dengan fitur kustomisasi seperti warna latar belakang ala *sticky note* dan penyematan catatan penting.

## Screenshots

Berikut adalah tampilan dari aplikasi MyNote:

                 Beranda                  |                 Catatan Baru                 |                 Edit Catatan                 |                 About                  |
:----------------------------------------:|:--------------------------------------------:|:--------------------------------------------:|:--------------------------------------:|
 ![Screenshot 1](screenshots/beranda.png) | ![Screenshot 2](screenshots/catatanbaru.png) | ![Screenshot 3](screenshots/editcatatan.png) | ![Screenshot 4](screenshots/about.png) |

---

## Fitur Utama

-   **Kustomisasi Warna**: Pilih warna latar belakang yang berbeda untuk setiap catatan agar lebih terorganisir dan menarik secara visual.
-   **Sematkan Catatan (Pin)**: Tandai catatan penting agar selalu muncul di urutan paling atas daftar.
-   **Riwayat Waktu**: Secara otomatis mencatat tanggal dan jam terakhir kali catatan dibuat atau diperbarui.
-   **Penyimpanan Permanen**: Data catatan disimpan secara aman di penyimpanan perangkat menggunakan `SharedPreferences` dan `Gson`, sehingga data tidak hilang saat aplikasi ditutup.
-   **Navigasi Modern**: Perpindahan antar layar yang mulus menggunakan *Navigation Compose*.
-   **Halaman Tentang (About)**: Informasi mengenai pengembang aplikasi.

## Teknologi yang Digunakan

-   **Bahasa**: Kotlin
-   **UI Framework**: Jetpack Compose (Material 3)
-   **Arsitektur**: MVVM (Model-View-ViewModel)
-   **Navigasi**: Navigation Compose
-   **Penyimpanan Data**: SharedPreferences & Gson
-   **Manajemen State**: StateFlow & Lifecycle-aware components

