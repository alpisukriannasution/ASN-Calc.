# Pemberitahuan Hak Cipta dan Atribusi

**ASN Calc.** (`com.asnstudio.asncalc`) — ASN Suite — ASN Studio

## Pengembang

Copyright (C) 2026 Alpi Sukrian Nasution (ASN Studio).

Pengembangan baru dan modifikasi dalam proyek ini diatribusikan kepada Alpi Sukrian Nasution.

## Proyek asal: OpenCalc

ASN Calc. adalah fork dari **OpenCalc** (https://github.com/clementwzk/OpenCalc), dirilis di bawah **GNU General Public License v3.0**. Menurut F-Droid, pembuat aslinya adalah Darkempire78 (https://github.com/Darkempire78/OpenCalc).

Komponen yang berasal dari OpenCalc tetap mengikuti hak cipta dan lisensi GPL-3.0 proyek tersebut:

| Komponen | Asal |
|---|---|
| `MainActivity.kt` (logika penyuntingan ekspresi dan tombol; tampilan hasil dimodifikasi) | OpenCalc, dimodifikasi |
| `calculator/` (`Calculator`, `CalculationFlags`, `parser/Expression`, `parser/NumberFormatter`) | OpenCalc, dimodifikasi |
| Unit test `ExpressionUnitTest`, `NumberFormatterTest` | Mengikuti komponen yang diuji |

## Komponen dan pengembangan baru oleh Alpi Sukrian Nasution

- Umpan balik sentuh tanpa ripple (`ui/KeyPressFeedback`) dan drawable tombol
- Judul "Kalkulator", tata letak dan padding layar, awalan "=" pada hasil sementara (v1.1)
- Sistem desain ASN Suite: warna, dimensi, tema, gaya, prefiks `asn_`
- `ui/KeypadLayout`, `ui/TextFit`, `ui/SystemBars`, `ui/AsnSnack`
- Ikon aplikasi (foreground `#F2F3F5`, background `#1C1D21`)
- Identitas aplikasi: nama, application ID, dokumentasi

## Lisensi

Seluruh karya turunan ini didistribusikan di bawah GPL-3.0; teks lengkap ada di [LICENSE](LICENSE). Komponen pihak ketiga lain tercantum di [LICENSES.md](LICENSES.md).
