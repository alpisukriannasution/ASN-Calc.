# ASN Calc.

Kalkulator aritmetika dasar untuk Android dengan tema gelap, bagian dari **ASN Suite**. Fork dari [OpenCalc](https://github.com/clementwzk/OpenCalc) (GPL-3.0).

| | |
|---|---|
| **Developer** | Alpi Sukrian Nasution |
| **Perusahaan** | ASN Studio |
| **Rangkaian aplikasi** | ASN Suite |
| **Versi** | 1.1 (versionCode 2) |
| **Package** | `com.asnstudio.asncalc` |
| **Bahasa antarmuka** | Bahasa Indonesia |

## Deskripsi

ASN Calc. adalah aplikasi satu layar yang menghitung ekspresi aritmetika secara langsung saat diketik. Hasil sementara tampil di bawah ekspresi dengan awalan **=**, dan menekan **=** mengubah ekspresi menjadi hasil akhir. Seluruh perhitungan memakai `BigDecimal`, sehingga bilangan besar tetap eksak dan operasi seperti `0,1 + 0,2` menghasilkan `0,3` tanpa galat floating point.

Aplikasi tidak meminta izin apa pun, tidak memakai jaringan, dan tidak menyimpan data.

## Fitur

- Operasi tambah, kurang, kali, bagi, persen, dan tanda kurung.
- Pratinjau hasil langsung saat mengetik.
- Persen kontekstual: `100 + 10%` bernilai `110`, sedangkan `100 × 10%` bernilai `10`.
- Perkalian implisit: `2(3)`, `(2)(3)`, dan `(2)3` bernilai `6`.
- Kurung tutup yang belum ditulis ditambahkan otomatis: `2×(3+2` bernilai `10`.
- Pemisah ribuan dan tanda desimal mengikuti locale perangkat.
- Kursor dapat dipindahkan; penyisipan dan penghapusan menjaga format angka.
- Tekan lama tombol hapus untuk mengosongkan seluruh ekspresi.
- Tekan lama hasil untuk menyalinnya ke papan klip.
- Pesan kesalahan: "Tidak dapat membagi dengan 0", "Format tidak valid", dan "Nilai terlalu besar".
- Ukuran teks menyesuaikan panjang ekspresi agar selalu muat satu baris.
- Umpan balik haptic dan animasi tekan tombol tanpa ripple (perubahan ukuran dan warna yang lembut).
- Judul "Kalkulator" di kiri atas dan margin layar yang seragam.
- Tampilan edge-to-edge, splash screen Android 12+, ikon adaptif dengan lapisan monokrom.
- Penyesuaian dimensi untuk mode lanskap dan layar lebar (sw600dp, sw840dp).

Perilaku yang perlu diketahui:

- Hasil dibulatkan ke 10 digit desimal (`HALF_EVEN`), lalu angka nol di belakang koma dibuang.
- Pembagian tak habis dihitung dengan presisi 40 digit sebelum dibulatkan.
- Panjang ekspresi dibatasi 500 karakter.
- Aktivitas diatur `showWhenLocked`, sehingga kalkulator dapat dibuka di atas layar kunci.

## Arsitektur

Aplikasi berupa satu `Activity` dengan View System berbasis XML. Logika perhitungan dipisahkan dari UI sehingga dapat diuji sebagai unit test JVM murni.

```
Input pengguna ──► MainActivity
                     │
                     ├─ NumberFormatter   menyisipkan pemisah ribuan pada tampilan
                     │
                     └─ evaluate()
                          ├─ Expression         normalisasi: × ÷ → * /, hapus pemisah, 
                          │                     perkalian implisit, persen, kurung otomatis
                          └─ Calculator         parser rekursif (ekspresi → suku → faktor)
                                                berbasis BigDecimal
                                 │
                                 └─ CalculationFlags   syntaxError / divisionByZero / overflow
```

| Komponen | Tanggung jawab |
|---|---|
| `MainActivity` | Menyambungkan tombol, logika penyuntingan ekspresi, menampilkan hasil dan galat, salin ke papan klip |
| `calculator/Calculator` | Evaluator aritmetika `+ - * /`, kurung, dan tanda unary |
| `calculator/parser/Expression` | Mengubah teks tampilan menjadi ekspresi bersih, termasuk penanganan persen |
| `calculator/parser/NumberFormatter` | Memformat angka dengan pemisah ribuan sesuai locale |
| `calculator/CalculationFlags` | Penampung status galat perhitungan |
| `ui/KeypadLayout` | Grid tombol dengan jumlah kolom tetap dan satu kali pass pengukuran |
| `ui/TextFit` | Menyesuaikan ukuran teks agar muat satu baris |
| `ui/KeyPressFeedback` | Animasi ukuran dan warna saat tombol ditekan (tanpa ripple) |
| `ui/SystemBars` | Edge-to-edge gelap dan penerapan inset system bar |
| `ui/AsnSnack` | Snackbar ringan (ditampilkan pada Android 12L ke bawah; Android 13+ memakai konfirmasi salin bawaan sistem) |

## Teknologi

| Komponen | Versi |
|---|---|
| Kotlin | 2.0.0 |
| Android Gradle Plugin | 8.8.0 |
| Gradle | 8.10.2 |
| JDK untuk build | 17 |
| compileSdk / targetSdk | 35 |
| minSdk | 26 (Android 8.0) |
| Bytecode target | Java 8 |
| UI | View System (XML) + AppCompat, tanpa Compose |
| Font | Manrope variable (bobot 400, 600, 700) |

## Dependency

Dependency runtime (dideklarasikan di `gradle/libs.versions.toml`):

| Library | Versi |
|---|---|
| `androidx.core:core-ktx` | 1.13.1 |
| `androidx.activity:activity` | 1.9.3 |
| `androidx.appcompat:appcompat` | 1.7.0 |

Dependency pengujian: `junit:junit` 4.13.2.

Rincian lisensi seluruh komponen pihak ketiga ada di [LICENSES.md](LICENSES.md).

## Struktur Proyek

```
.
├── .github/workflows/build.yml   Workflow build APK debug
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/asnstudio/asncalc/
│       │   │   ├── MainActivity.kt
│       │   │   ├── calculator/           Logika perhitungan dan parser
│       │   │   └── ui/                   Komponen tampilan
│       │   └── res/                      Layout, drawable, font, nilai, tema
│       └── test/                         Unit test (ExpressionUnitTest, NumberFormatterTest)
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── CHANGELOG.md
├── LICENSE
├── LICENSES.md
├── NOTICE.md
└── README.md
```

## Persyaratan Sistem

Perangkat: Android 8.0 (API 26) atau lebih baru.

Lingkungan build:

- JDK 17
- Android SDK dengan platform `android-35` dan build-tools yang sesuai
- Gradle 8.10.2 (atau Android Studio yang kompatibel dengan AGP 8.8.0)

## Konfigurasi dan Build

1. Pastikan `ANDROID_HOME` mengarah ke Android SDK, atau buat `local.properties` berisi `sdk.dir=/jalur/ke/Android/Sdk` (berkas ini diabaikan Git).
2. Build APK debug:

   ```
   gradle assembleDebug
   ```

   APK dihasilkan di `app/build/outputs/apk/debug/app-debug.apk`. APK debug ditandatangani dengan debug keystore bawaan Android SDK (`~/.android/debug.keystore`) yang dibuat otomatis oleh Gradle; repositori ini tidak menyimpan keystore apa pun.
3. Jalankan unit test:

   ```
   gradle testDebugUnitTest
   ```

Catatan Gradle Wrapper: berkas `gradlew` dan `gradle/wrapper/gradle-wrapper.jar` di repositori ini berasal dari Gradle 4.6, sedangkan `gradle-wrapper.properties` menunjuk Gradle 8.10.2. Untuk menyelaraskannya, jalankan sekali `gradle wrapper --gradle-version 8.10.2` dengan Gradle terpasang, lalu commit hasilnya.

## CI

Workflow `.github/workflows/build.yml` berjalan pada setiap push dan dapat dijalankan manual (`workflow_dispatch`). Alurnya: checkout, JDK 17, Gradle 8.10.2, `gradle assembleDebug`, lalu APK diunggah sebagai artifact `asn-calc-debug-apk` (retensi 30 hari). Workflow tidak membuat release, tag, deployment, maupun publikasi.

## Hak Cipta dan Lisensi

Hak cipta © 2026 Alpi Sukrian Nasution, ASN Studio, atas pengembangan baru dan modifikasi.

ASN Calc. adalah fork dari [OpenCalc](https://github.com/clementwzk/OpenCalc) dan sebagai karya turunan didistribusikan di bawah **GNU General Public License v3.0** (lihat [LICENSE](LICENSE)). Komponen yang berasal dari OpenCalc tetap tunduk pada hak cipta pemilik aslinya; rincian atribusi ada di [NOTICE.md](NOTICE.md). Komponen pihak ketiga lain tercantum di [LICENSES.md](LICENSES.md). Riwayat perubahan ada di [CHANGELOG.md](CHANGELOG.md).
