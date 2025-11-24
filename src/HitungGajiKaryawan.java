// Selamat siang
// Nama saya Niko Ruslan Firmansyah dengan NIM 055769562
// Saya disini akan membuat sebuah program dengan kasus menghitung gaji karyawan

// Saya tidak membuat video untuk program ini karena menurut saya kode ini tidak jauh
// berbeda dengan kode sebelumnya yaitu tugas 2. Pada kode kali ini saya hanya memodifikasinya
// sedikit dari kode tugas 2 sebelumnya yaitu pada bagian menentukan gaji pokok berdasarkan golongan
// yang dimana sebelumnya hanya if dan else if dan sekarang menggunakan array sehingga array ditambahkan
// untuk memodifikasi bagian penggantian variabel gaji pokok, penggantian untuk persentase lembur, akses input.

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Scanner;

public class HitungGajiKaryawan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Array untuk gaji pokok berdasarkan golongan (bagian ini yang saya modifikasi dari tugas 2 sebelumnya)
        double[] gajiPokokArray = {5000000, 6500000, 9500000};
        // Array untuk persentase lembur berdasarkan jam lembur (ini juga yang di modifikasi dari tugas 2)
        double[] persenLemburArray = {30, 32, 34, 36, 38};

        // Deklarasi variabel
        String golongan = "";
        int jamLembur = 0;
        double gajiPokok = 0;
        double persenLembur = 0;
        double gajiLembur;
        double totalGaji;

        // Sistem looping untuk input golongan
        boolean golonganValid = false;
        while (!golonganValid) {
            System.out.print("Masukkan golongan karyawan (A/B/C): ");
            golongan = scanner.nextLine().toUpperCase();

            if (golongan.equals("A") || golongan.equals("B") || golongan.equals("C")) {
                golonganValid = true;
            } else {
                System.out.println("Error: Golongan tidak valid! Masukkan A, B, atau C.");
                System.out.println();
            }
        }

        // Sistem looping untuk input jam lembur
        boolean jamLemburValid = false;
        while (!jamLemburValid) {
            System.out.print("Masukkan jam lembur: ");

            // Validasi untuk supaya berupa angka dan tidak boleh negatif
            if (scanner.hasNextInt()) {
                jamLembur = scanner.nextInt();

                if (jamLembur >= 0) {
                    jamLemburValid = true;
                } else {
                    System.out.println("Error: Jam lembur tidak boleh negatif!");
                    System.out.println();
                }
            } else {
                System.out.println("Error: Masukkan angka yang valid!");
                System.out.println();
                scanner.next();
            }
        }

        scanner.close();

        // Menentukan gaji pokok dari array berdasarkan golongan
        if (golongan.equals("A")) {
            gajiPokok = gajiPokokArray[0]; // Array index 0 untuk golongan A
        } else if (golongan.equals("B")) {
            gajiPokok = gajiPokokArray[1]; // Array index 1 untuk golongan B
        } else if (golongan.equals("C")) {
            gajiPokok = gajiPokokArray[2]; // Array index 2 untuk golongan C
        }

        // Menentukan persen lembur dari array berdasarkan jam lembur
        if (jamLembur == 1) {
            persenLembur = persenLemburArray[0]; // Array index 0 untuk 1 jam
        } else if (jamLembur == 2) {
            persenLembur = persenLemburArray[1]; // Array index 1 untuk 2 jam
        } else if (jamLembur == 3) {
            persenLembur = persenLemburArray[2]; // Array index 2 untuk 3 jam
        } else if (jamLembur == 4) {
            persenLembur = persenLemburArray[3]; // Array index 3 untuk 4 jam
        } else if (jamLembur >= 5) {
            persenLembur = persenLemburArray[4]; // Array index 4 untuk >=5 jam
        }

        // Menghitung gaji lembur dan total gaji
        gajiLembur = gajiPokok * (persenLembur / 100.0);
        totalGaji = gajiPokok + gajiLembur;

        // Format output menjadi Rupiah
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,###", symbols);

        // Format data gaji
        String gajiPokokStr = "Rp " + df.format(gajiPokok);
        String gajiLemburStr = "Rp " + df.format(gajiLembur);
        String totalGajiStr = "Rp " + df.format(totalGaji);

        // Menampilkan hasil perhitungannya
        System.out.println();
        System.out.println("==== HASIL PERHITUNGAN GAJI KARYAWAN ====");
        System.out.println("Golongan    : " + golongan);
        System.out.println("Jam Lembur  : " + jamLembur + " Jam");
        System.out.println("--------------------------------");
        System.out.println("Gaji Pokok  : " + gajiPokokStr);
        System.out.println("Gaji Lembur : " + gajiLemburStr);
        System.out.println("Total Gaji  : " + totalGajiStr);
        System.out.println("========================================");

    }
}