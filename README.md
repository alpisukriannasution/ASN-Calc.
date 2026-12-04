# ASN Calc.

Kalkulator aritmetika dasar untuk Android dengan tema gelap. Bagian dari **ASN Suite**.

Saya mengembangkan ASN Calc. sebagai *custom build* dari [OpenCalc](https://github.com/clementwzk/OpenCalc), yang berlisensi GPL-3.0. Lihat [Lisensi](#lisensi).

| | |
|---|---|
| Versi | 1.1 (versionCode 2) |
| Pengembang | Alpi Sukrian Nasution, ASN Studio |
| Package | `com.asnstudio.asncalc` |
| Android | minimum 8.0 (API 26); compileSdk dan targetSdk 35 |

## Deskripsi

Aplikasi satu layar yang menghitung ekspresi secara langsung saat diketik. Hasil sementara tampil di bawah ekspresi dengan awalan **=**; menekan **=** mengubah ekspresi menjadi hasil akhir. Seluruh perhitungan memakai `BigDecimal`, sehingga `0,1 + 0,2` menghasilkan `0,3` tanpa galat floating point. Aplikasi tidak meminta izin, tidak memakai jaringan, dan tidak menyimpan data.

## Fitur

- Tambah, kurang, kali, bagi, persen, dan tanda kurung; pratinjau hasil langsung.
- Persen kontekstual: `100 + 10%` = `110`, sedangkan `100 × 10%` = `10`.
- Perkalian implisit (`2(3)`, `(2)3`) dan penutupan kurung otomatis (`2×(3+2` = `10`).
- Pemisah ribuan dan tanda desimal mengikuti locale perangkat; kursor dapat dipindahkan tanpa merusak format angka.
- Tekan lama tombol hapus untuk mengosongkan ekspresi; tekan lama hasil untuk menyalin.
- Pesan galat: "Tidak dapat membagi dengan 0", "Format tidak valid", "Nilai terlalu besar".
- Ukuran teks menyesuaikan panjang ekspresi; umpan balik haptic dan animasi tekan tanpa ripple.
- Edge-to-edge, splash screen Android 12+, ikon adaptif dengan lapisan monokrom, dan tata letak lanskap serta layar lebar (sw600dp, sw840dp).

Batasan perilaku: hasil dibulatkan ke 10 digit desimal (`HALF_EVEN`) dan angka nol di belakang koma dibuang; pembagian tak habis dihitung dengan presisi 40 digit; ekspresi maksimum 500 karakter; aktivitas diatur `showWhenLocked` sehingga dapat dibuka di atas layar kunci.

## Arsitektur

Satu `Activity` berbasis View System (XML). Logika perhitungan terpisah dari UI sehingga dapat diuji sebagai unit test JVM.

```
MainActivity ──► NumberFormatter        pemisah ribuan pada tampilan
     └─────────► evaluate()
                   ├─ Expression        normalisasi: × ÷ → * /, perkalian implisit, persen, kurung otomatis
                   └─ Calculator        parser rekursif berbasis BigDecimal
                        └─ CalculationFlags   syntaxError / divisionByZero / overflow
```

| Komponen | Tanggung jawab |
|---|---|
| `MainActivity` | Tombol, penyuntingan ekspresi, hasil dan galat, salin ke papan klip |
| `calculator/` | `Calculator`, `CalculationFlags`, `parser/Expression`, `parser/NumberFormatter` |
| `ui/KeypadLayout` | Grid tombol dengan kolom tetap dan satu kali pass pengukuran |
| `ui/TextFit` | Menyesuaikan ukuran teks agar muat satu baris |
| `ui/KeyPressFeedback` | Animasi ukuran dan warna saat tombol ditekan |
| `ui/SystemBars` | Edge-to-edge gelap dan inset system bar |
| `ui/AsnSnack` | Snackbar ringan untuk Android 12L ke bawah (Android 13+ memakai konfirmasi salin bawaan sistem) |

## Teknologi

| Komponen | Versi |
|---|---|
| Kotlin | 2.0.0 |
| Android Gradle Plugin | 8.8.0 |
| Gradle | 8.10.2 |
| JDK untuk build | 17 |
| Bytecode target | Java 8 |
| `androidx.core:core-ktx` | 1.13.1 |
| `androidx.activity:activity` | 1.9.3 |
| `androidx.appcompat:appcompat` | 1.7.0 |
| `junit:junit` (uji unit) | 4.13.2 |
| Font Manrope (variabel; bobot 400, 600, 700) | 4.505 |

Versi dideklarasikan di `gradle/libs.versions.toml`. UI memakai View System dan AppCompat, tanpa Compose.

## Struktur proyek

```
.github/workflows/build.yml
app/src/main/java/com/asnstudio/asncalc/{MainActivity.kt, calculator/, ui/}
app/src/main/res/
app/src/test/                   ExpressionUnitTest, NumberFormatterTest
gradle/libs.versions.toml
CHANGELOG.md  LICENSE  LICENSES.md  NOTICE.md  README.md
```

## Build

Prasyarat: JDK 17 dan Android SDK (platform `android-35`). Tentukan lokasi SDK lewat `ANDROID_HOME` atau `local.properties` (`sdk.dir=...`, diabaikan Git).

```bash
gradle assembleDebug          # app/build/outputs/apk/debug/app-debug.apk
gradle testDebugUnitTest      # uji unit
```

APK debug ditandatangani dengan debug keystore bawaan Android; saya tidak menyimpan keystore di repositori.

**Catatan wrapper.** `gradlew` dan `gradle-wrapper.jar` berasal dari Gradle 4.6, sedangkan `gradle-wrapper.properties` menunjuk Gradle 8.10.2. Saya akan menyelaraskannya dengan menjalankan `gradle wrapper --gradle-version 8.10.2`, lalu meng-commit hasilnya; sampai saat itu, gunakan `gradle` yang terpasang.

Workflow CI (`build.yml`) berjalan pada *push* dan pemicu manual: build `assembleDebug` dengan JDK 17 lalu mengunggah artifact `asn-calc-debug-apk` (30 hari). Saya tidak mengotomatiskan rilis atau publikasi.

## Lisensi

GNU General Public License v3.0 ([LICENSE](LICENSE)).

- © 2026 Alpi Sukrian Nasution, ASN Studio: pengembangan baru dan modifikasi yang saya lakukan.
- Komponen yang berasal dari OpenCalc tetap tunduk pada hak cipta pemilik aslinya ([NOTICE.md](NOTICE.md)).

Lisensi komponen pihak ketiga: [LICENSES.md](LICENSES.md). Riwayat perubahan: [CHANGELOG.md](CHANGELOG.md).
