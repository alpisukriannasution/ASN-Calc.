# Lisensi Komponen Pihak Ketiga

Dokumen ini memuat lisensi komponen pihak ketiga yang dipakai oleh ASN Calc. (ASN Suite, ASN Studio, Alpi Sukrian Nasution). Kode sumber proyek ini dilisensikan GPL-3.0 (lihat `LICENSE`); atribusi OpenCalc ada di `NOTICE.md`.

## Ringkasan

### Komponen yang ikut terdistribusi di dalam APK

| Komponen | Versi | Pemilik hak cipta | Lisensi | Kewajiban |
|---|---|---|---|---|
| `androidx.core:core-ktx` | 1.13.1 | The Android Open Source Project | Apache-2.0 | Sertakan salinan lisensi; pertahankan pemberitahuan hak cipta |
| `androidx.activity:activity` | 1.9.3 | The Android Open Source Project | Apache-2.0 | Sama seperti di atas |
| `androidx.appcompat:appcompat` | 1.7.0 | The Android Open Source Project | Apache-2.0 | Sama seperti di atas |
| Dependency transitif AndroidX (`core`, `lifecycle-*`, `savedstate`, `fragment`, `appcompat-resources`, `vectordrawable*`, `customview*`, `startup-runtime`, `profileinstaller`, `annotation*`, `collection*`, dan sejenisnya) | Ditentukan Gradle | The Android Open Source Project | Apache-2.0 | Sama seperti di atas |
| `com.google.guava:listenablefuture` (artefak stub, tarikan transitif AndroidX) | 1.0 | Google LLC | Apache-2.0 | Sama seperti di atas |
| `org.jetbrains.kotlin:kotlin-stdlib` | Mengikuti versi Kotlin (2.0.0) | JetBrains s.r.o. dan kontributor Kotlin | Apache-2.0 | Sama seperti di atas |
| `org.jetbrains:annotations` (tarikan transitif Kotlin stdlib) | Ditentukan Gradle | JetBrains s.r.o. | Apache-2.0 | Sama seperti di atas |
| Font Manrope (`res/font/manrope_vf.ttf`) | 4.505 | The Manrope Project Authors | SIL OFL 1.1 | Sertakan pemberitahuan hak cipta dan teks lisensi; jangan menjual font berdiri sendiri; nama font yang dimodifikasi tidak boleh memakai Reserved Font Name (jika ada) |
| Bentuk ikon backspace (`res/drawable/asn_ic_backspace.xml`) | n/a | Google LLC (Material Design Icons) | Apache-2.0 | Sama seperti di atas |

### Komponen yang hanya dipakai saat build, pengujian, atau CI (tidak ada di dalam APK)

| Komponen | Versi | Pemilik hak cipta | Lisensi |
|---|---|---|---|
| Android Gradle Plugin | 8.8.0 | The Android Open Source Project | Apache-2.0 |
| Kotlin Gradle Plugin | 2.0.0 | JetBrains s.r.o. dan kontributor Kotlin | Apache-2.0 |
| Gradle dan Gradle Wrapper (`gradle-wrapper.jar` ikut tersimpan di repositori) | Wrapper tersimpan: 4.6; target: 8.10.2 | Gradle, Inc. dan kontributor | Apache-2.0 |
| `junit:junit` (hanya untuk unit test) | 4.13.2 | Kontributor JUnit | EPL-1.0 (https://www.eclipse.org/legal/epl-v10.html) |
| `org.hamcrest:hamcrest-core` (tarikan transitif JUnit) | 1.3 | www.hamcrest.org | BSD-3-Clause |
| `actions/checkout`, `actions/setup-java`, `actions/upload-artifact`, `gradle/actions/setup-gradle` (CI) | v4 | GitHub, Inc. dan Gradle, Inc. | MIT |

Komponen build/test/CI tidak didistribusikan bersama APK, sehingga kewajiban penyertaan lisensinya tidak berlaku pada APK. Teks lisensi EPL-1.0, BSD-3-Clause, dan MIT tidak disalin di sini karena komponen tersebut tidak diredistribusikan; rujuk URL resmi masing-masing bila diperlukan.

### Komponen yang diturunkan dari OpenCalc

| Komponen | Pemilik hak cipta | Lisensi |
|---|---|---|
| Bagian OpenCalc dalam `MainActivity` dan `calculator/` (lihat `NOTICE.md`) | Darkempire78 dan kontributor OpenCalc (https://github.com/clementwzk/OpenCalc) | GPL-3.0 |

### Aset milik proyek (tanpa atribusi pihak ketiga)

Ikon peluncur (`ic_launcher_foreground.xml`), seluruh warna, dimensi, tema, gaya, dan drawable tombol (prefiks `asn_`) merupakan bagian dari sistem desain ASN Suite. Tidak ditemukan atribusi pihak ketiga pada berkas-berkas ini di dalam repositori.

## Catatan Verifikasi

- Versi dependency langsung berasal dari `gradle/libs.versions.toml`. Daftar dependency transitif dan versi persisnya ditentukan oleh Gradle saat resolusi dan belum dapat diverifikasi di lingkungan audit ini (tanpa jaringan). Jalankan `gradle :app:dependencies --configuration releaseRuntimeClasspath` untuk mendapatkan daftar pastinya. Seluruh artefak AndroidX berlisensi Apache-2.0, sehingga perbedaan versi transitif tidak mengubah kewajiban lisensi.
- Hak cipta font Manrope diambil dari metadata di dalam berkas font (`Copyright 2019 The Manrope Project Authors (https://github.com/googlefonts/manrope)`, versi 4.505). Metadata font tidak memuat teks lisensi maupun deklarasi Reserved Font Name. Lisensi SIL OFL 1.1 ditetapkan dari proyek upstream dan perlu dicocokkan dengan berkas `OFL.txt` upstream bila tersedia.
- Bentuk ikon backspace identik dengan ikon "backspace" pada Material Design Icons. Asal-usul ikon tidak tercatat di repositori; atribusi di atas ditetapkan secara konservatif.
- Distribusi APK kepada pihak lain mewajibkan pemberitahuan hak cipta dan salinan lisensi di atas disertakan (misalnya lewat layar "Lisensi" di dalam aplikasi atau berkas yang menyertai APK). Aplikasi saat ini tidak memiliki layar semacam itu; kewajiban ini tidak timbul selama APK hanya dipakai pribadi.

---

## Teks Lisensi

### SIL Open Font License 1.1 (Manrope)

```
Copyright 2019 The Manrope Project Authors (https://github.com/googlefonts/manrope)

This Font Software is licensed under the SIL Open Font License, Version 1.1.
This license is copied below, and is also available with a FAQ at:
https://openfontlicense.org


-----------------------------------------------------------
SIL OPEN FONT LICENSE Version 1.1 - 26 February 2007
-----------------------------------------------------------

PREAMBLE
The goals of the Open Font License (OFL) are to stimulate worldwide
development of collaborative font projects, to support the font creation
efforts of academic and linguistic communities, and to provide a free and
open framework in which fonts may be shared and improved in partnership
with others.

The OFL allows the licensed fonts to be used, studied, modified and
redistributed freely as long as they are not sold by themselves. The
fonts, including any derivative works, can be bundled, embedded,
redistributed and/or sold with any software provided that any reserved
names are not used by derivative works. The fonts and derivatives,
however, cannot be released under any other type of license. The
requirement for fonts to remain under this license does not apply
to any document created using the fonts or their derivatives.

DEFINITIONS
"Font Software" refers to the set of files released by the Copyright
Holder(s) under this license and clearly marked as such. This may
include source files, build scripts and documentation.

"Reserved Font Name" refers to any names specified as such after the
copyright statement(s).

"Original Version" refers to the collection of Font Software components as
distributed by the Copyright Holder(s).

"Modified Version" refers to any derivative made by adding to, deleting,
or substituting -- in part or in whole -- any of the components of the
Original Version, by changing formats or by porting the Font Software to a
new environment.

"Author" refers to any designer, engineer, programmer, technical
writer or other person who contributed to the Font Software.

PERMISSION & CONDITIONS
Permission is hereby granted, free of charge, to any person obtaining
a copy of the Font Software, to use, study, copy, merge, embed, modify,
redistribute, and sell modified and unmodified copies of the Font
Software, subject to the following conditions:

1) Neither the Font Software nor any of its individual components,
in Original or Modified Versions, may be sold by itself.

2) Original or Modified Versions of the Font Software may be bundled,
redistributed and/or sold with any software, provided that each copy
contains the above copyright notice and this license. These can be
included either as stand-alone text files, human-readable headers or
in the appropriate machine-readable metadata fields within text or
binary files as long as those fields can be easily viewed by the user.

3) No Modified Version of the Font Software may use the Reserved Font
Name(s) unless explicit written permission is granted by the corresponding
Copyright Holder. This restriction only applies to the primary font name as
presented to the users.

4) The name(s) of the Copyright Holder(s) or the Author(s) of the Font
Software shall not be used to promote, endorse or advertise any
Modified Version, except to acknowledge the contribution(s) of the
Copyright Holder(s) and the Author(s) or with their explicit written
permission.

5) The Font Software, modified or unmodified, in part or in whole,
must be distributed entirely under this license, and must not be
distributed under any other license. The requirement for fonts to
remain under this license does not apply to any document created
using the Font Software.

TERMINATION
This license becomes null and void if any of the above conditions are
not met.

DISCLAIMER
THE FONT SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO ANY WARRANTIES OF
MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT
OF COPYRIGHT, PATENT, TRADEMARK, OR OTHER RIGHT. IN NO EVENT SHALL THE
COPYRIGHT HOLDER BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
INCLUDING ANY GENERAL, SPECIAL, INDIRECT, INCIDENTAL, OR CONSEQUENTIAL
DAMAGES, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
FROM, OUT OF THE USE OR INABILITY TO USE THE FONT SOFTWARE OR FROM
OTHER DEALINGS IN THE FONT SOFTWARE.
```

### Apache License 2.0 (AndroidX, Kotlin, Material Design Icons, dan komponen Apache-2.0 lainnya)

Pemberitahuan hak cipta: Copyright The Android Open Source Project (AndroidX, Android Gradle Plugin); Copyright JetBrains s.r.o. dan kontributor Kotlin (Kotlin, JetBrains annotations); Copyright Google LLC (Guava listenablefuture, Material Design Icons); Copyright Gradle, Inc. (Gradle).

```
                                 Apache License
                           Version 2.0, January 2004
                        http://www.apache.org/licenses/

   TERMS AND CONDITIONS FOR USE, REPRODUCTION, AND DISTRIBUTION

   1. Definitions.

      "License" shall mean the terms and conditions for use, reproduction,
      and distribution as defined by Sections 1 through 9 of this document.

      "Licensor" shall mean the copyright owner or entity authorized by
      the copyright owner that is granting the License.

      "Legal Entity" shall mean the union of the acting entity and all
      other entities that control, are controlled by, or are under common
      control with that entity. For the purposes of this definition,
      "control" means (i) the power, direct or indirect, to cause the
      direction or management of such entity, whether by contract or
      otherwise, or (ii) ownership of fifty percent (50%) or more of the
      outstanding shares, or (iii) beneficial ownership of such entity.

      "You" (or "Your") shall mean an individual or Legal Entity
      exercising permissions granted by this License.

      "Source" form shall mean the preferred form for making modifications,
      including but not limited to software source code, documentation
      source, and configuration files.

      "Object" form shall mean any form resulting from mechanical
      transformation or translation of a Source form, including but
      not limited to compiled object code, generated documentation,
      and conversions to other media types.

      "Work" shall mean the work of authorship, whether in Source or
      Object form, made available under the License, as indicated by a
      copyright notice that is included in or attached to the work
      (an example is provided in the Appendix below).

      "Derivative Works" shall mean any work, whether in Source or Object
      form, that is based on (or derived from) the Work and for which the
      editorial revisions, annotations, elaborations, or other modifications
      represent, as a whole, an original work of authorship. For the purposes
      of this License, Derivative Works shall not include works that remain
      separable from, or merely link (or bind by name) to the interfaces of,
      the Work and Derivative Works thereof.

      "Contribution" shall mean any work of authorship, including
      the original version of the Work and any modifications or additions
      to that Work or Derivative Works thereof, that is intentionally
      submitted to Licensor for inclusion in the Work by the copyright owner
      or by an individual or Legal Entity authorized to submit on behalf of
      the copyright owner. For the purposes of this definition, "submitted"
      means any form of electronic, verbal, or written communication sent
      to the Licensor or its representatives, including but not limited to
      communication on electronic mailing lists, source code control systems,
      and issue tracking systems that are managed by, or on behalf of, the
      Licensor for the purpose of discussing and improving the Work, but
      excluding communication that is conspicuously marked or otherwise
      designated in writing by the copyright owner as "Not a Contribution."

      "Contributor" shall mean Licensor and any individual or Legal Entity
      on behalf of whom a Contribution has been received by Licensor and
      subsequently incorporated within the Work.

   2. Grant of Copyright License. Subject to the terms and conditions of
      this License, each Contributor hereby grants to You a perpetual,
      worldwide, non-exclusive, no-charge, royalty-free, irrevocable
      copyright license to reproduce, prepare Derivative Works of,
      publicly display, publicly perform, sublicense, and distribute the
      Work and such Derivative Works in Source or Object form.

   3. Grant of Patent License. Subject to the terms and conditions of
      this License, each Contributor hereby grants to You a perpetual,
      worldwide, non-exclusive, no-charge, royalty-free, irrevocable
      (except as stated in this section) patent license to make, have made,
      use, offer to sell, sell, import, and otherwise transfer the Work,
      where such license applies only to those patent claims licensable
      by such Contributor that are necessarily infringed by their
      Contribution(s) alone or by combination of their Contribution(s)
      with the Work to which such Contribution(s) was submitted. If You
      institute patent litigation against any entity (including a
      cross-claim or counterclaim in a lawsuit) alleging that the Work
      or a Contribution incorporated within the Work constitutes direct
      or contributory patent infringement, then any patent licenses
      granted to You under this License for that Work shall terminate
      as of the date such litigation is filed.

   4. Redistribution. You may reproduce and distribute copies of the
      Work or Derivative Works thereof in any medium, with or without
      modifications, and in Source or Object form, provided that You
      meet the following conditions:

      (a) You must give any other recipients of the Work or
          Derivative Works a copy of this License; and

      (b) You must cause any modified files to carry prominent notices
          stating that You changed the files; and

      (c) You must retain, in the Source form of any Derivative Works
          that You distribute, all copyright, patent, trademark, and
          attribution notices from the Source form of the Work,
          excluding those notices that do not pertain to any part of
          the Derivative Works; and

      (d) If the Work includes a "NOTICE" text file as part of its
          distribution, then any Derivative Works that You distribute must
          include a readable copy of the attribution notices contained
          within such NOTICE file, excluding those notices that do not
          pertain to any part of the Derivative Works, in at least one
          of the following places: within a NOTICE text file distributed
          as part of the Derivative Works; within the Source form or
          documentation, if provided along with the Derivative Works; or,
          within a display generated by the Derivative Works, if and
          wherever such third-party notices normally appear. The contents
          of the NOTICE file are for informational purposes only and
          do not modify the License. You may add Your own attribution
          notices within Derivative Works that You distribute, alongside
          or as an addendum to the NOTICE text from the Work, provided
          that such additional attribution notices cannot be construed
          as modifying the License.

      You may add Your own copyright statement to Your modifications and
      may provide additional or different license terms and conditions
      for use, reproduction, or distribution of Your modifications, or
      for any such Derivative Works as a whole, provided Your use,
      reproduction, and distribution of the Work otherwise complies with
      the conditions stated in this License.

   5. Submission of Contributions. Unless You explicitly state otherwise,
      any Contribution intentionally submitted for inclusion in the Work
      by You to the Licensor shall be under the terms and conditions of
      this License, without any additional terms or conditions.
      Notwithstanding the above, nothing herein shall supersede or modify
      the terms of any separate license agreement you may have executed
      with Licensor regarding such Contributions.

   6. Trademarks. This License does not grant permission to use the trade
      names, trademarks, service marks, or product names of the Licensor,
      except as required for reasonable and customary use in describing the
      origin of the Work and reproducing the content of the NOTICE file.

   7. Disclaimer of Warranty. Unless required by applicable law or
      agreed to in writing, Licensor provides the Work (and each
      Contributor provides its Contributions) on an "AS IS" BASIS,
      WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
      implied, including, without limitation, any warranties or conditions
      of TITLE, NON-INFRINGEMENT, MERCHANTABILITY, or FITNESS FOR A
      PARTICULAR PURPOSE. You are solely responsible for determining the
      appropriateness of using or redistributing the Work and assume any
      risks associated with Your exercise of permissions under this License.

   8. Limitation of Liability. In no event and under no legal theory,
      whether in tort (including negligence), contract, or otherwise,
      unless required by applicable law (such as deliberate and grossly
      negligent acts) or agreed to in writing, shall any Contributor be
      liable to You for damages, including any direct, indirect, special,
      incidental, or consequential damages of any character arising as a
      result of this License or out of the use or inability to use the
      Work (including but not limited to damages for loss of goodwill,
      work stoppage, computer failure or malfunction, or any and all
      other commercial damages or losses), even if such Contributor
      has been advised of the possibility of such damages.

   9. Accepting Warranty or Additional Liability. While redistributing
      the Work or Derivative Works thereof, You may choose to offer,
      and charge a fee for, acceptance of support, warranty, indemnity,
      or other liability obligations and/or rights consistent with this
      License. However, in accepting such obligations, You may act only
      on Your own behalf and on Your sole responsibility, not on behalf
      of any other Contributor, and only if You agree to indemnify,
      defend, and hold each Contributor harmless for any liability
      incurred by, or claims asserted against, such Contributor by reason
      of your accepting any such warranty or additional liability.

   END OF TERMS AND CONDITIONS

   APPENDIX: How to apply the Apache License to your work.

      To apply the Apache License to your work, attach the following
      boilerplate notice, with the fields enclosed by brackets "[]"
      replaced with your own identifying information. (Don't include
      the brackets!)  The text should be enclosed in the appropriate
      comment syntax for the file format. We also recommend that a
      file or class name and description of purpose be included on the
      same "printed page" as the copyright notice for easier
      identification within third-party archives.

   Copyright [yyyy] [name of copyright owner]

   Licensed under the Apache License, Version 2.0 (the "License");
   you may not use this file except in compliance with the License.
   You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.
```
