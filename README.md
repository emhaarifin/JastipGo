# JastipGo

Aplikasi Android sederhana untuk mencatat layanan jasa titip (jastip) belanja. Pelanggan menitipkan barang yang ingin dibeli, Admin membelikannya di toko, mencatat harganya, lalu mengantar barang ke pemesan.

- Bahasa: Java, layout XML
- minSdk 26, targetSdk 37, Java 17
- Library: AppCompat, Material Components (BottomNavigationView), RecyclerView
- Tanpa backend, tanpa database. Data pesanan disimpan di memori.

| Splash | Login | Pesanan (Admin) | Profil (User) |
|---|---|---|---|
| ![Splash](screenshots/01_splash.png) | ![Login](screenshots/02_login.png) | ![Pesanan Admin](screenshots/08_admin_orders.png) | ![Profil User](screenshots/15_user_profile.png) |

## Akun

| Username | Password | Status (Spinner) |
|---|---|---|
| admin | admin123 | Admin |
| user | user123 | User |

Login hanya berhasil jika ketiga isian cocok. Contoh: `admin` + `admin123` + status `User` ditolak.

## Menjalankan

```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`. Atau buka folder `JastipGo/` di Android Studio lalu Run.

## Struktur

```text
app/src/main/java/com/example/jastipgo/
├── SplashActivity.java
├── LoginActivity.java
├── RegisterActivity.java
├── DashboardActivity.java
├── fragments/   HomeFragment, OrderFragment, ProfileFragment
├── models/      Order, OrderData
├── adapters/    OrderAdapter
└── utils/       SessionManager
```

## Activity

| Activity | Fungsi |
|---|---|
| SplashActivity | Layar pertama (launcher). Menampilkan logo, nama, dan tagline. `Handler.postDelayed` 3000 ms lalu membuka Login dan `finish()`, sehingga Back dari Login tidak kembali ke Splash. Jika aplikasi ditutup sebelum 3 detik, `removeCallbacks` membatalkan perpindahan. |
| LoginActivity | Input username, password, Spinner status (Admin, User). Tombol Masuk memvalidasi field kosong lalu mencocokkan akun statis di `isAccountValid()`. Jika cocok: `SessionManager.login()`, kirim username dan status lewat Intent extras ke Dashboard, lalu `finish()`. Jika tidak: pesan merah di atas form. Reset mengosongkan semua input. Tombol Daftar membuka Register. |
| RegisterActivity | Form yang sama dengan Login. Tombol Daftar tidak mendaftarkan akun; aplikasi menampilkan pesan bahwa pendaftaran belum dibuka. Reset mengosongkan input. Tombol Masuk menutup Register (`finish()`) dan kembali ke Login. |
| DashboardActivity | Header berisi inisial, username, dan status (dari Intent extras), serta tombol Keluar. BottomNavigationView dengan 3 menu mengganti Fragment di `fragmentContainer` lewat `FragmentManager.replace()`, tanpa membuka Activity baru. Keluar memanggil `SessionManager.logout()` dan membuka Login dengan `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`. |

## Fragment dan hak akses

| Fragment | Fungsi | Admin | User |
|---|---|---|---|
| HomeFragment (Beranda) | Sapaan, jumlah titipan belum selesai, jumlah per status, nilai semua titipan, penjelasan layanan, ringkasan akses | Ya | Ya |
| OrderFragment (Pesanan) | RecyclerView daftar pesanan: nama barang, pemesan, harga, status | Lihat, tambah, ubah status, hapus | Hanya lihat |
| ProfileFragment (Profil) | Username, status, daftar hak akses (Ya/Tidak), informasi aplikasi | Ya | Ya |

Pembatasan User diterapkan dua lapis: tombol dan form disembunyikan (`View.GONE`), dan method `addOrder()`, `advanceStatus()`, `confirmDelete()` di OrderFragment memeriksa `SessionManager.isAdmin()` lewat `canEdit()` sebelum mengubah data.

Status pesanan berurutan: Menunggu, Dibeli, Dikirim, Selesai. Tombol "Tandai ..." memajukan satu langkah; tombol hilang saat status Selesai. Hapus selalu meminta konfirmasi lewat AlertDialog.

## Data

`OrderData` menyimpan `ArrayList<Order>` statis berisi 3 contoh. Perubahan terlihat di semua menu selama aplikasi berjalan dan kembali ke contoh awal saat aplikasi dibuka ulang.
