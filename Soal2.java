// nama class wajib sama kayak nama file biar gak error pas di-compile
public class Soal2 {
    // program mulai jalan dari sini pas di run
    public static void main(String[] args) {
        // masukin semua nilai kuisnya Andi ke satu array biar gampang diolah pake loop
        int[] nilai = {70, 85, 90, 60, 75};
        // mulai dari nol dulu buat nampung hasil penjumlahan semua nilai nanti
        int total = 0;
        // anggap dulu nilai pertama yang paling gede buat patokan awal bandingin
        int tertinggi = nilai[0];
        // sama juga, nilai pertama dipake dulu jadi patokan nilai paling kecil
        int terendah = nilai[0];

        // ulangin sepanjang isi array biar gak perlu nulis manual satu-satu
        for (int i = 0; i < nilai.length; i++) {
            // tambahin nilai yang lagi dicek ke total biar dapet jumlah semuanya
            total += nilai[i];
            // cek nilai sekarang lebih gede gak dari rekor tertinggi sebelumnya
            if (nilai[i] > tertinggi) {
                // kalo lebih gede, ganti nilai tertingginya pake yang ini
                tertinggi = nilai[i];
            }
            // cek kebalikannya, nilai sekarang lebih kecil gak dari yang paling rendah tadi
            if (nilai[i] < terendah) {
                // kalo emang lebih kecil, update nilai terendahnya jadi yang sekarang
                terendah = nilai[i];
            }
        }

        // ubah total ke double dulu sebelum dibagi biar koma-komanya gak kepotong
        double rataRata = (double) total / nilai.length;
        // siapin variabel status dulu, isinya nunggu hasil cek rata-rata di bawah
        String status;

        // syarat lulusnya kan minimal 70, jadi dicek dulu nyampe segitu gak
        if (rataRata >= 70) {
            // karena udah nyampe 70 atau lebih, berarti Andi lulus
            status = "Lulus";
        // kalo ternyata masih di bawah 70 ya masuk ke sini
        } else {
            // belum nyampe batas lulus, jadi statusnya diset remedial
            status = "Remedial";
        }

        // tampilin rata-ratanya biar keliatan hasil itungan nilai kuis Andi
        System.out.println("Rata-rata      : " + rataRata);
        // tampilin nilai paling tinggi yang tadi ketemu dari loop
        System.out.println("Nilai tertinggi: " + tertinggi);
        // tampilin juga nilai paling rendahnya biar lengkap
        System.out.println("Nilai terendah : " + terendah);
        // terakhir tampilin statusnya Andi lulus atau malah remedial
        System.out.println("Status         : " + status);
    }
}
