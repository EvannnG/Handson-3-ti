package Task4;

public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * Latihan Perbandingan
         * Tujuan: Mengenal cara membandingkan angka, huruf, dan teks.
         * Hasil perbandingan adalah true (benar) atau false (salah).
         */

        // ===== PERBANDINGAN ANGKA =====
        System.out.println("=== PERBANDINGAN ANGKA ===");

        int firstNum = 25;
        int secondNum = 18;

        System.out.println("25 > 18? " + (firstNum > secondNum));
        System.out.println("25 < 18? " + (firstNum < secondNum));
        System.out.println("25 >= 18? " + (firstNum >= secondNum));
        System.out.println("25 <= 18? " + (firstNum <= secondNum));
        System.out.println("25 == 18? " + (firstNum == secondNum));
        System.out.println("25 != 18? " + (firstNum != secondNum));

        // ===== PERBANDINGAN DESIMAL =====
        System.out.println("\n=== PERBANDINGAN DESIMAL ===");

        double price1 = 19.99;
        double price2 = 20.0;

        System.out.println("19.99 < 20.0? " + (price1 < price2));
        System.out.println("Selisih kurang dari 1? " + (Math.abs(price1 - price2) < 1.0));

        double a = 0.1 + 0.2;
        double b = 0.3;
        System.out.println("0.1 + 0.2 == 0.3? " + (a == b));
        System.out.println("Nilai 0.1 + 0.2: " + a);

        // ===== PERBANDINGAN HURUF =====
        System.out.println("\n=== PERBANDINGAN HURUF ===");

        char huruf1 = 'A';
        char huruf2 = 'B';
        char hurufKecil = 'a';
        char angkaChar = '5';

        System.out.println("'A' < 'B'? " + (huruf1 < huruf2));
        System.out.println("'a' < 'A'? " + (hurufKecil < huruf1));
        System.out.println("'5' adalah angka? " + (angkaChar >= '0' && angkaChar <= '9'));

        // ===== PERBANDINGAN TEKS =====
        System.out.println("\n=== PERBANDINGAN TEKS ===");

        String name1 = "Java";
        String name2 = "Java";
        String name3 = new String("Java");
        String name4 = "java";

        System.out.println("name1 == name2? " + (name1 == name2)); // sama objek
        System.out.println("name1 == name3? " + (name1 == name3)); // beda objek
        System.out.println("name1.equals(name3)? " + name1.equals(name3)); // cek isi
        System.out.println("Periksa huruf besar/kecil: " + name1.equals(name4));
        System.out.println("Abaikan huruf besar/kecil: " + name1.equalsIgnoreCase(name4));

        // ===== CONTOH KEHIDUPAN =====
        System.out.println("\n=== CONTOH KEHIDUPAN ===");

        int nilai = 85;
        int lulus = 60;
        int honor = 90;

        System.out.println("Apakah lulus? " + (nilai >= lulus));
        System.out.println("Apakah masuk honor? " + (nilai >= honor));

        int umur = 17;
        int umurMenyetir = 16;
        int umurMemilih = 18;
        int umurMinum = 21;

        System.out.println("Boleh menyetir? " + (umur >= umurMenyetir));
        System.out.println("Boleh memilih? " + (umur >= umurMemilih));
        System.out.println("Boleh minum alkohol? " + (umur >= umurMinum));

        double hargaAsli = 100;
        double batasDiskon = 50;
        int umurPelanggan = 65;
        int umurSenior = 60;

        boolean diskonBesar = hargaAsli > batasDiskon;
        boolean diskonSenior = umurPelanggan >= umurSenior;
        boolean dapatDiskon = diskonBesar || diskonSenior;

        System.out.println("Diskon besar? " + diskonBesar);
        System.out.println("Diskon senior? " + diskonSenior);
        System.out.println("Mendapat diskon? " + dapatDiskon);

        // ===== BATAS NILAI =====
        System.out.println("\n=== BATAS NILAI ===");

        int skor = 100;
        System.out.println("Skor di antara 0-100? " + (skor >= 0 && skor <= 100));

        skor = 0;
        System.out.println("Skor 0 valid? " + (skor >= 0 && skor <= 100));
        skor = 100;
        System.out.println("Skor 100 valid? " + (skor >= 0 && skor <= 100));
        skor = -1;
        System.out.println("Skor -1 valid? " + (skor >= 0 && skor <= 100));
        skor = 101;
        System.out.println("Skor 101 valid? " + (skor >= 0 && skor <= 100));

        int suhu = 25;
        System.out.println("Suhu -10 sampai 40? " + (suhu >= -10 && suhu <= 40));

        // ===== RANTAI PERBANDINGAN =====
        System.out.println("\n=== RANTAI PERBANDINGAN ===");

        int tinggi = 175;
        int tinggiMin = 160;
        int tinggiMax = 200;
        System.out.println("Tinggi dalam rentang? " + (tinggi >= tinggiMin && tinggi <= tinggiMax));

        // Penilaian huruf
        skor = 85;
        if (skor >= 90) {
            System.out.println("Nilai: A");
        } else if (skor >= 80) {
            System.out.println("Nilai: B");
        } else if (skor >= 70) {
            System.out.println("Nilai: C");
        } else if (skor >= 60) {
            System.out.println("Nilai: D");
        } else {
            System.out.println("Nilai: F");
        }
    }
}
