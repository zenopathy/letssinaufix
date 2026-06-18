# LET'S SINAU

## Deskripsi Aplikasi

**Let's Sinau** merupakan aplikasi mobile pembelajaran Aksara Jawa yang dirancang untuk siswa Sekolah Dasar. Aplikasi ini menggabungkan pendekatan **gamifikasi**, **speech-to-text**, dan **Natural Language Processing (NLP) menggunakan algoritma Levenshtein Distance** untuk menciptakan pengalaman belajar yang interaktif, menyenangkan, dan efektif.

Melalui berbagai materi pembelajaran, permainan edukatif, serta kuis berbasis suara, siswa dapat mempelajari bentuk, bunyi, dan pelafalan Aksara Jawa secara mandiri maupun sebagai media pendukung pembelajaran di sekolah.

---

## Tujuan Aplikasi

* Meningkatkan minat belajar Aksara Jawa pada siswa Sekolah Dasar.
* Menyediakan media pembelajaran yang interaktif dan mudah digunakan.
* Membantu siswa berlatih membaca dan melafalkan Aksara Jawa.
* Memberikan evaluasi otomatis terhadap jawaban siswa menggunakan teknologi NLP.

---

## Fitur Utama

### 1. Materi Pembelajaran

* Pengenalan Aksara Jawa Dasar.
* Materi Sandhangan.
* Materi Pasangan.
* Materi Angka Jawa.
* Tampilan visual yang menarik dan mudah dipahami.

### 2. Gamifikasi

* Sistem Level Pembelajaran.
* Perolehan Poin (Score).
* Badge atau Achievement.
* Progress Pembelajaran.

### 3. Mini Games Edukatif

* Tebak Aksara Jawa.
* Mencocokkan Huruf dan Bunyi.
* Tantangan Pembelajaran Interaktif.

### 4. Speech to Aksara

* Pengguna menjawab soal menggunakan suara.
* Memanfaatkan teknologi Speech-to-Text.
* Mendukung latihan pengucapan Aksara Jawa.

### 5. Evaluasi Jawaban dengan NLP

* Menggunakan Algoritma Levenshtein Distance.
* Mengukur tingkat kemiripan antara jawaban pengguna dan jawaban yang benar.
* Memberikan hasil:

  * Benar
  * Hampir Benar
  * Salah

### 6. Statistik dan Progress Belajar

* Riwayat skor pengguna.
* Monitoring perkembangan belajar.
* Rekap hasil kuis dan permainan.

---

## Teknologi yang Digunakan

### Frontend

* Kotlin
* Android Studio

### Backend Processing

* Speech Recognition API
* Natural Language Processing (NLP)

### Algoritma

* Levenshtein Distance
* String Similarity Matching

### Library

* Android SpeechRecognizer
* TextToSpeech
* Material Design Components

---

## Struktur Proyek

```text
LetsSinau/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/letssinau/
│   │   │   │       ├── activities/
│   │   │   │       ├── adapters/
│   │   │   │       ├── models/
│   │   │   │       ├── utils/
│   │   │   │       └── speech/
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   └── mipmap/
│   │   │
│   │   └── AndroidManifest.xml
│   │
│   └── build.gradle
│
├── docs/
│   ├── screenshots/
│   └── documentation/
│
├── README.md
└── LICENSE
```

---

## Instalasi

### Prasyarat

* Android Studio Hedgehog atau versi terbaru.
* JDK 17 atau lebih baru.
* Android SDK.
* Perangkat Android atau Emulator.

### Langkah Instalasi

1. Clone repository:

```bash
git clone https://github.com/username/lets-sinau.git
```

2. Masuk ke folder project:

```bash
cd lets-sinau
```

3. Buka project menggunakan Android Studio.

4. Sinkronisasi Gradle:

```bash
Sync Project with Gradle Files
```

5. Jalankan aplikasi pada emulator atau perangkat Android:

```bash
Run > Run App
```

---

## Panduan Penggunaan

### Memulai Pembelajaran

1. Buka aplikasi Let's Sinau.
2. Pilih menu Materi.
3. Pelajari materi Aksara Jawa yang tersedia.
4. Lanjutkan ke kuis atau permainan untuk menguji pemahaman.

### Menggunakan Fitur Speech to Aksara

1. Pilih menu Speech to Aksara.
2. Tekan tombol mikrofon.
3. Ucapkan jawaban sesuai soal yang ditampilkan.
4. Sistem akan mengubah suara menjadi teks.
5. Algoritma Levenshtein Distance akan mengevaluasi tingkat kemiripan jawaban.
6. Hasil evaluasi akan ditampilkan secara otomatis.

### Bermain Mini Games

1. Pilih menu Games.
2. Pilih level permainan.
3. Selesaikan tantangan yang tersedia.
4. Kumpulkan poin dan raih achievement.

---

## Metode Evaluasi Jawaban

Aplikasi menggunakan algoritma Levenshtein Distance untuk menghitung tingkat kemiripan antara hasil transkripsi suara pengguna dan jawaban yang benar.

Rumus Similarity:

```text
Similarity = (1 - Distance / MaxLength) × 100%
```

Keterangan:

* Similarity : Persentase kemiripan.
* Distance : Nilai Levenshtein Distance.
* MaxLength : Panjang karakter terbesar dari kedua string.

Semakin tinggi nilai Similarity, semakin besar tingkat kesesuaian jawaban pengguna dengan jawaban yang benar.

---

## Kontribusi

Kontribusi sangat terbuka untuk pengembangan aplikasi ini.

Langkah kontribusi:

1. Fork repository.
2. Buat branch baru.

```bash
git checkout -b fitur-baru
```

3. Commit perubahan.

```bash
git commit -m "Menambahkan fitur baru"
```

4. Push ke branch.

```bash
git push origin fitur-baru
```

5. Buat Pull Request.

---

## Lisensi

Project ini dikembangkan untuk kebutuhan penelitian dan pengembangan media pembelajaran Aksara Jawa.

Hak cipta © 2026 Let's Sinau Team.

---

## Tim Pengembang

**Let's Sinau**
Aplikasi Mobile Pembelajaran Aksara Jawa Berbasis Gamifikasi dan NLP Levenshtein Distance.

Dikembangkan sebagai media pembelajaran interaktif untuk mendukung pelestarian budaya dan peningkatan literasi Aksara Jawa pada siswa Sekolah Dasar.
