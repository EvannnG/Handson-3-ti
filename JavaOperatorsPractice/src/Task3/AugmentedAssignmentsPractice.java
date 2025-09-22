package Task3;

public class AugmentedAssignmentsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Augmented Assignments
         *
         * Tujuan: Melatih penggunaan operator augmented assignment
         * (+=, -=, *=, /=, %=) agar lebih efisien dibanding penulisan biasa.
         */

        // ===== AUGMENTED ASSIGNMENTS DASAR =====
        System.out.println("=== AUGMENTED ASSIGNMENTS DASAR ===");

        // Deklarasi variabel score
        int score = 100;
        score += 25; // tambah 25
        System.out.println("Setelah += 25: " + score);

        score -= 15; // kurangi 15
        System.out.println("Setelah -= 15: " + score);

        score *= 2;  // kali 2
        System.out.println("Setelah *= 2 : " + score);

        score /= 4;  // bagi 4
        System.out.println("Setelah /= 4 : " + score);

        score %= 10; // sisa bagi 10
        System.out.println("Setelah %= 10: " + score);

        // ===== PERBANDINGAN DENGAN REGULAR ASSIGNMENTS =====
        System.out.println("\n=== PERBANDINGAN: AUGMENTED vs REGULAR ===");

        int value1 = 50;
        int value2 = 50;

        // Penjumlahan dengan cara biasa vs augmented
        value1 = value1 + 30;
        value2 += 30;
        System.out.println("value1: " + value1 + ", value2: " + value2);

        // Reset nilai ke 80
        value1 = 80;
        value2 = 80;

        // Perkalian dengan cara biasa vs augmented
        value1 = value1 * 3;
        value2 *= 3;
        System.out.println("value1: " + value1 + ", value2: " + value2);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Simulasi saldo bank
        double bankBalance = 1000;
        bankBalance += 250; // deposit
        bankBalance -= 75;  // tarik uang
        bankBalance *= 1.05; // bunga 5%
        System.out.println("Saldo akhir bank: " + bankBalance);

        // Counter penjualan dan produksi
        int totalSales = 0;
        totalSales += 150;
        totalSales += 200;
        totalSales += 175;

        double productionCount = 1000;
        productionCount -= 25;   // barang cacat
        productionCount *= 1.1;  // bonus produksi 10%
        System.out.println("Total Penjualan: " + totalSales);
        System.out.println("Jumlah Produksi akhir: " + productionCount);

        // ===== BEKERJA DENGAN TIPE DATA BERBEDA =====
        System.out.println("\n=== TIPE DATA BERBEDA ===");

        // Suhu dalam Celsius
        double temperature = 20.5;
        temperature += 5.7;     // naik suhu
        temperature *= 1.8;     // kali 1.8
        temperature += 32;      // tambah 32 -> Fahrenheit
        System.out.println("Suhu dalam Fahrenheit: " + temperature);

        // Penggabungan String
        String message = "Hello";
        message += " World";
        message += "!";
        System.out.println("Pesan: " + message);

        // Pertumbuhan investasi majemuk
        double investment = 5000;
        investment *= 1.07; // tahun 1
        investment *= 1.07; // tahun 2
        investment *= 1.07; // tahun 3
        System.out.println("Nilai investasi akhir: " + investment);
        System.out.println("Profit: " + (investment - 5000));
    }
}
