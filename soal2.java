import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {

        Scanner soal2 = new Scanner (System.in);

        double gajiPokok = 0;
        double tTransport = 0;
        double tMakan = 0;
        double totalGaji = 0;
        boolean dataMenu = false;

        boolean ulangi = true;

        while (ulangi) {

            System.out.println("========== MENU ==========");
            System.out.println("1. Tampilkan Gaji Per Bulan");
            System.out.println("2. Tampilkan Gaji Per Tahun");
            System.out.println("3. Tampilkan Total Potongan Kesehatan Satu Tahun");
            System.out.println("4. Keluar dari Program");
            System.out.print("Pilih menu (1-4): ");
            int menu = soal2.nextInt();

            switch (menu) {

            case 1:
                    System.out.print("Masukkan gaji pokok: ");
                    gajiPokok = soal2.nextDouble();

                    System.out.print("Masukkan tunjangan transport: ");
                    tTransport = soal2.nextDouble();

                    System.out.print("Masukkan tunjangan makan: ");
                    tMakan = soal2.nextDouble();

                    double potongan = gajiPokok * 0.10;
                    totalGaji = (gajiPokok - potongan) + tTransport + tMakan;

                    System.out.println("=== Hasil Gaji Per Bulan ===");
                    System.out.printf("Gaji Bersih Per Bulan: ", totalGaji);

                    if (totalGaji < 5000000) {
                        System.out.println("Pendapatan Rendah");
                    } else if (totalGaji <= 10000000) {
                        System.out.println("Pendapatan Sedang");
                    } else {
                        System.out.println("Pendapatan Tinggi");
                    }

                    dataMenu = true;
                    break;

            case 2:
                    if (dataMenu) {
                        System.out.println("Data Gaji Bulanan Belum Tersedia");
                    } else {
                        System.out.println("=== Gaji Per Tahun ===");
                        double gajiTahun = totalGaji * 12;

                        System.out.printf("Total Gaji Bersih Setahun: ", gajiTahun);

                        if (totalGaji < 5000000) {
                            System.out.println("Pendapatan Rendah");
                        } else if (totalGaji <= 10000000) {
                            System.out.println("Pendapatan Sedang");
                        } else {
                            System.out.println("Pendapatan Tinggi");
                        }
                    }
                    break;

            case 3:
                    if (dataMenu) {
                        System.out.println("Data gaji bulanan belum tersedia.");
                    } else {
                        System.out.println("=== Potongan Kesehatan ===");
                        double potonganBulanan = gajiPokok * 0.10;
                        double potonganSetahun = potonganBulanan * 12;

                        System.out.printf("Total Potongan Kesehatan Setahun:", potonganSetahun);
                    }
                    break;

            case 4:
                    System.out.println("Anda keluar dari program");
                    ulangi = false;
                    continue;

            default:
                    System.out.println("Pilihan Salah");
        }
            System.out.print("Apakah kamu ingin kembali ke menu utama? (ya, mau/tidak): ");
            String jawab = soal2.next();

            if (jawab.equals("ya, mau")) {
                ulangi = false;
                System.out.println("Program selesai.");
    }
            soal2.close();
}  
}
}
    

