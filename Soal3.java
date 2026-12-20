// nama class wajib sama kayak nama file biar gak error pas di-compile
public class Soal3 {
    // bikin satu method aja biar itungan parkirnya bisa dipake ulang tanpa copas kode
    static int hitungBiaya(int jam) {
        // siapin variabel biaya dulu, isinya nunggu hasil itungan sesuai lama parkirnya
        int biaya;
        // jaga-jaga kalo jam parkirnya nol atau minus biar itungannya gak jadi aneh
        if (jam <= 0) {
            // kalo gak parkir atau jamnya gak masuk akal ya gak usah ditagih
            biaya = 0;
        // kalo beneran parkir minimal sejam, itung pake tarif normalnya
        } else {
            // jam pertama kena 3rb, terus sisa jamnya (jam - 1) dikali 2rb tiap jam
            biaya = 3000 + (jam - 1) * 2000;
        }

        // kan aturannya maksimal 15rb sehari, jadi dicek dulu kelewatan gak
        if (biaya > 15000) {
            // kalo lewat dari 15rb, langsung dipatok mentok di 15rb aja
            biaya = 15000;
        }
        // balikin hasil biaya parkirnya biar bisa dipake pas dipanggil di main
        return biaya;
    }

    // program mulai jalan dari sini
    public static void main(String[] args) {
        // panggil method buat itung biaya motor pertama yang parkir 1 jam
        int motor1 = hitungBiaya(1);
        // panggil method yang sama buat motor kedua yang parkir 4 jam
        int motor2 = hitungBiaya(4);
        // panggil lagi buat motor ketiga yang parkir 10 jam, biar kena batas maksimal
        int motor3 = hitungBiaya(10);
        // jumlahin biaya ketiga motor biar ketauan total pendapatan Pak Joko
        int total = motor1 + motor2 + motor3;

        // tampilin biaya motor pertama biar keliatan itungan untuk 1 jam
        System.out.println("Motor 1 (1 jam)  : Rp" + motor1);
        // tampilin biaya motor kedua yang parkir 4 jam
        System.out.println("Motor 2 (4 jam)  : Rp" + motor2);
        // tampilin biaya motor ketiga yang harusnya mentok di 15rb
        System.out.println("Motor 3 (10 jam) : Rp" + motor3);
        // terakhir tampilin total duit parkir yang terkumpul dari ketiga motor
        System.out.println("Total pendapatan : Rp" + total);
    }
}