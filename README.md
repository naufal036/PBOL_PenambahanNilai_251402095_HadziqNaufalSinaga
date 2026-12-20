## Soal 1 — Warung Kopi Bu Sari

Bu Sari punya warung kopi kecil di depan kampus. Satu gelas kopi dijual **Rp5.000** dan satu gelas teh dijual **Rp3.000**. Bantu Bu Sari membuat program kasir sederhana.

- Program meminta pengguna memasukkan **jumlah kopi** dan **jumlah teh** yang dibeli (gunakan `Scanner`).
- Hitung **total harga** dari harga satuan dikali jumlah gelas.
- Jika total harga **minimal Rp50.000**, pembeli mendapat **diskon 10%**. Jika kurang dari itu, tidak ada diskon.
- Tampilkan total harga, jumlah diskon, dan **total yang harus dibayar**.

**Contoh keluaran (kopi = 8, teh = 4):**
```text
Jumlah kopi : 8
Jumlah teh  : 4
Total harga : Rp52000
Diskon      : Rp5200
Total bayar : Rp46800
```

*Topik: variabel, input, operasi aritmatika, if-else.*

---

## Soal 2 — Nilai Kuis Andi

Andi baru selesai mengikuti 5 kuis praktikum dan ingin tahu apakah ia lulus. Nilai kuisnya adalah: **70, 85, 90, 60, 75**. Bantu Andi menghitungnya.

- Simpan kelima nilai tersebut dalam sebuah **array**.
- Gunakan **perulangan for** untuk menjumlahkan semua nilai, lalu hitung **rata-ratanya**.
- Cari juga **nilai tertinggi** dan **nilai terendah** dari array tersebut.
- Jika rata-rata **minimal 70**, tampilkan status **Lulus**. Jika kurang, tampilkan **Remedial**.

**Contoh keluaran:**
```text
Rata-rata      : 76.0
Nilai tertinggi: 90
Nilai terendah : 60
Status         : Lulus
```

*Topik: array, perulangan for, if-else.*

---

## Soal 3 — Parkir Kampus

Pak Joko adalah petugas parkir di kampus. Tarif parkir motor: **jam pertama Rp3.000**, setiap **jam berikutnya Rp2.000**, dan biaya **maksimal Rp15.000** per hari. Bantu Pak Joko menghitung biaya parkir dengan **method**.

- Buat sebuah method `hitungBiaya(int jam)` yang mengembalikan (`return`) biaya parkir sesuai tarif di atas.
- Di method `main`, panggil method tersebut untuk **tiga motor** yang parkir selama **1 jam, 4 jam, dan 10 jam**.
- Tampilkan biaya parkir setiap motor, lalu tampilkan juga **total pendapatan** dari ketiganya.
- Method **tidak boleh disalin** tiga kali. Method harus dipanggil berulang dengan jam yang berbeda.

**Contoh keluaran:**
```text
Motor 1 (1 jam)  : Rp3000
Motor 2 (4 jam)  : Rp9000
Motor 3 (10 jam) : Rp15000
Total pendapatan : Rp27000
```

*Topik: method, parameter dan return, if-else.*

---

## Komentar Logika

Setiap baris kode diberi komentar di atasnya yang menjelaskan **mengapa** baris tersebut ditulis, bukan sekadar mengulang isi kodenya. Contoh penulisan:

```java
// Total harga dihitung dari harga satuan dikali jumlah barang yang dibeli
int total = harga * jumlah;
```
