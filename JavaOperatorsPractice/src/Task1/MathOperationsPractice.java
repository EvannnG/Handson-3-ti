package Task1;

public class MathOperationsPractice {
    public static void main(String[] args) {
        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1
        int num1 = 25;
        int num2 = 4;
        int jumlah = num1 + num2;
        int kurang = num1 - num2;
        int kali = num1 * num2;
        int bagi = num1 / num2;
        int sisa = num1 % num2;

        System.out.println("Jumlah: " + jumlah);
        System.out.println("Kurang: " + kurang);
        System.out.println("Kali: " + kali);
        System.out.println("Bagi: " + bagi);
        System.out.println("Sisa: " + sisa);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        // Latihan 2
        int bagiInt = 17 / 5;
        double bagiFloat = 17.0 / 5;
        double bagiCast = (double)17 / 5;

        System.out.println("Bagi integer: " + bagiInt);
        System.out.println("Bagi float: " + bagiFloat);
        System.out.println("Bagi cast: " + bagiCast);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        // Latihan 3
        double panjang = 12.5;
        double lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        double harga = 15.99;
        int jumlahBarang = 3;
        double total = jumlahBarang * harga * 1.08;

        double celcius = 25;
        double fahrenheit = (celcius * 9.0 / 5) + 32;

        int hari = 50;
        int minggu = hari / 7;
        int sisaHari = hari % 7;

        System.out.println("Luas: " + luas);
        System.out.println("Keliling: " + keliling);
        System.out.println("Total harga: $" + total);
        System.out.println("Fahrenheit: " + fahrenheit + "°F");
        System.out.println("Minggu: " + minggu);
        System.out.println("Sisa hari: " + sisaHari);

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4
        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan * waktu;

        double pokok = 1000;
        double bunga = 0.05;
        int tahun = 3;
        double jumlahAkhir = pokok * Math.pow(1 + bunga, tahun);

        double rataRata = (85 + 92 + 78 + 96 + 88) / 5.0;

        System.out.println("Jarak: " + jarak + " km");
        System.out.println("Jumlah akhir: $" + jumlahAkhir);
        System.out.println("Rata-rata: " + rataRata);
    }
}

