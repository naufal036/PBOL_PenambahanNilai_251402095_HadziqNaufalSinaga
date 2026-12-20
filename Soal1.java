// gunanya supaya user bisa masukin angka sendiri nanti
import java.util.Scanner;

// nama class-nya wajib sama kayak nama file biar gak error pas dijalanin
public class Soal1 {
    // saat dijalankan, program mulai dari sini
    public static void main(String[] args) {
        // Bikin scanner baru buat ngambil ketikan dari keyboard
        Scanner input = new Scanner(System.in);

        // guananya memunculin tulisan Jumlah kopi : jadi user tau harus ngapain
        System.out.print("Jumlah kopi : ");
        // simpen jumlah kopi yang dibeli buat dikaliin harganya nanti
        int kopi = input.nextInt();
        // sama kayak tadi, biar ketikannya sejajar di samping
        System.out.print("Jumlah teh  : ");
        // simpen jumlah tehnya biar nanti bisa digabung sama harga kopi
        int teh = input.nextInt();

        // kopi 5rb sama teh 3rb dikaliin masing-masing dulu baru ditotalin
        int total = (kopi * 5000) + (teh * 3000);
        // bikin variabel diskon dulu, isinya nunggu hasil cek di bawah
        int diskon;

        // kan syarat promonya minimal 50rb, jadi dicek dulu nyampe segitu gak
        if (total >= 50000) {
            // karena nyampe 50rb, dapet potongan 10 persen dari total belanja
            diskon = total * 10 / 100;
        // kalo belum nyampe 50rb ya masuk ke sini
        } else {
            // gak dapet promo jadi diskonnya diset nol aja
            diskon = 0;
        }

        // duit yang beneran dibayar itu total awal dikurangin diskon
        int bayar = total - diskon;

        // tampilin harga sebelum diskon biar keliatan itungan awalnya
        System.out.println("Total harga : Rp" + total);
        // tampilin dapet potongan berapa, kalo gak dapet ya muncul Rp0
        System.out.println("Diskon      : Rp" + diskon);
        // ini harga bersih yang harus dibayar ke Bu Sari
        System.out.println("Total bayar : Rp" + bayar);

        // tutup scanner-nya soalnya udah gak dipake lagi biar gak kebuka terus
        input.close();
    }
}