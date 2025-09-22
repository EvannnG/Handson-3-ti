package Task2;
public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * LATIHAN: Unary Operators
         * Kita akan belajar operator yang hanya butuh satu angka/nilai
         */

        // ===== TAMBAH DAN KURANG ANGKA =====
        System.out.println("=== TAMBAH DAN KURANG ANGKA ===");

        // Latihan 1: Cara menambah dan mengurangi angka
        // - Bikin variabel 'counter' isi angka 5
        int counter = 5;
        System.out.println("counter awalnya: " + counter);

        // - Pakai ++counter (tambah dulu, baru pakai)
        System.out.println("++counter hasilnya: " + (++counter)); // Jadi 6
        System.out.println("counter sekarang: " + counter); // Tetap 6

        // - Pakai counter++ (pakai dulu, baru tambah)
        System.out.println("counter++ hasilnya: " + (counter++)); // Masih 6
        System.out.println("counter sekarang: " + counter); // Sekarang jadi 7

        // - Balik counter ke 5, terus pakai --counter (kurangi dulu, baru pakai)
        counter = 5;
        System.out.println("counter dikembalikan ke: " + counter);
        System.out.println("--counter hasilnya: " + (--counter)); // Jadi 4
        System.out.println("counter sekarang: " + counter); // Tetap 4

        // - Pakai counter-- (pakai dulu, baru kurangi)
        System.out.println("counter-- hasilnya: " + (counter--)); // Masih 4
        System.out.println("counter sekarang: " + counter); // Sekarang jadi 3

        // ===== BEDANYA ++ DI DEPAN VS DI BELAKANG =====
        System.out.println("\n=== BEDANYA ++ DI DEPAN VS DI BELAKANG ===");

        // Latihan 2: Lihat perbedaan ++ di depan dan di belakang
        // - Bikin dua angka: a = 10, b = 10
        int a = 10;
        int b = 10;

        // - Bikin 'hasil1' dari ++a (tambah a dulu, baru ambil nilainya)
        int hasil1 = ++a; // a jadi 11 dulu, terus hasil1 dapat 11
        System.out.println("++a: a = " + a + ", hasil1 = " + hasil1); // a = 11, hasil1 = 11

        // - Bikin 'hasil2' dari b++ (ambil nilai b dulu, baru tambah b)
        int hasil2 = b++; // hasil2 dapat 10 dulu, terus b jadi 11
        System.out.println("b++: b = " + b + ", hasil2 = " + hasil2); // b = 11, hasil2 = 10

        // PENJELASAN SIMPEL:
        // ++ di DEPAN = tambah dulu, baru pakai
        // ++ di BELAKANG = pakai dulu, baru tambah

        // ===== BEDANYA -- DI DEPAN VS DI BELAKANG =====
        System.out.println("\n=== BEDANYA -- DI DEPAN VS DI BELAKANG ===");

        // Latihan 3: Lihat perbedaan -- di depan dan di belakang
        // - Bikin dua angka: x = 8, y = 8
        int x = 8;
        int y = 8;

        // - Print --x (kurangi x dulu, baru tampilkan)
        System.out.println("--x hasilnya: " + (--x)); // x jadi 7, tampilkan 7
        System.out.println("x sekarang: " + x); // x = 7

        // - Print y-- (tampilkan y dulu, baru kurangi)
        System.out.println("y-- hasilnya: " + (y--)); // tampilkan 8, y jadi 7
        System.out.println("y sekarang: " + y); // y = 7

        // KAPAN PENGURANGAN TERJADI:
        // -- di DEPAN: kurangi dulu, baru pakai
        // -- di BELAKANG: pakai dulu, baru kurangi

        // ===== TANDA PLUS DAN MINUS =====
        System.out.println("\n=== TANDA PLUS DAN MINUS ===");

        // Latihan 4: Main dengan tanda plus dan minus
        // - Bikin angka positif 'angkaPositif' isi 42
        int angkaPositif = 42;
        System.out.println("angkaPositif: " + angkaPositif);

        // - Bikin angka negatif dari angkaPositif pakai tanda minus
        int angkaNegatif = -angkaPositif; // 42 jadi -42
        System.out.println("angkaNegatif: " + angkaNegatif);

        // - Bikin positif lagi dari angkaNegatif pakai minus lagi
        int balikPositif = -angkaNegatif; // -42 jadi 42 lagi
        System.out.println("balikPositif: " + balikPositif);

        // - Tampilkan semua angka
        System.out.println("Semua: positif=" + angkaPositif + ", negatif=" + angkaNegatif + ", balik=" + balikPositif);

        // - Tanda plus tidak mengubah apa-apa
        int tidakBerubah = +angkaPositif; // Tetap 42
        System.out.println("Pakai tanda +: " + tidakBerubah);

        // ===== KEBALIKAN TRUE/FALSE =====
        System.out.println("\n=== KEBALIKAN TRUE/FALSE ===");

        // Latihan 5: Main dengan kebalikan true/false
        // - Bikin boolean 'siap' isi true
        boolean siap = true;

        // - Bikin boolean 'belumSiap' kebalikan dari 'siap'
        boolean belumSiap = !siap; // true jadi false

        // - Tampilkan keduanya
        System.out.println("siap: " + siap + ", belumSiap: " + belumSiap);

        // - Cek apakah suatu angka BUKAN nol
        int angka = 5;
        boolean bukanNol = !(angka == 0); // atau bisa angka != 0
        System.out.println("Apakah " + angka + " bukan nol? " + bukanNol);

        // - Pakai !! (kebalikan dari kebalikan = asli lagi)
        boolean kembaliAsli = !!siap; // NOT NOT true = true lagi
        System.out.println("!! dari siap: " + kembaliAsli);

        // ===== CONTOH SEHARI-HARI =====
        System.out.println("\n=== CONTOH SEHARI-HARI ===");

        // Latihan 6: Pakai dalam kehidupan sehari-hari
        // - Bikin 'percobaan' mulai dari 0
        int percobaan = 0;

        // - Simulasi coba login 3 kali gagal
        System.out.println("Simulasi login gagal:");
        System.out.println("Percobaan ke: " + (++percobaan)); // 1
        System.out.println("Percobaan ke: " + (++percobaan)); // 2
        System.out.println("Percobaan ke: " + (++percobaan)); // 3

        // - Bikin 'nyawa' mulai dari 3
        int nyawa = 3;

        // - Simulasi hilang nyawa dalam game
        System.out.println("\nSimulasi hilang nyawa:");
        System.out.println("Nyawa tersisa: " + (--nyawa)); // 2
        System.out.println("Nyawa tersisa: " + (--nyawa)); // 1
        System.out.println("Nyawa tersisa: " + (--nyawa)); // 0

        // Latihan 7: Pakai dalam perulangan
        // - Perulangan naik dari 1 sampai 5
        System.out.println("\nPerulangan naik:");
        int i = 1;
        while (i <= 5) {
            System.out.println("Putaran ke: " + i);
            i++; // tambah 1 setelah ditampilkan
        }

        // - Perulangan turun dari 3 ke 1
        System.out.println("\nHitung mundur:");
        int mundur = 3;
        while (mundur > 0) {
            System.out.println("Mundur: " + mundur);
            mundur--; // kurangi 1 setelah ditampilkan
        }

        // ===== CONTOH RUMIT =====
        System.out.println("\n=== CONTOH RUMIT ===");

        // Latihan 8: Perhitungan yang agak rumit
        // - Bikin 'nilai' isi 5
        int nilai = 5;

        // TEBAKAN: nilai++ dapat 5 (terus nilai jadi 6), ++nilai dapat 7
        // Jadi: 5 + 7 = 12, nilai akhir = 7
        System.out.println("=== Hitung: nilai++ + ++nilai ===");
        System.out.println("nilai awal: " + nilai); // 5
        int hasil = nilai++ + ++nilai;
        // nilai++ dapat 5, nilai jadi 6
        // ++nilai buat nilai jadi 7, dapat 7
        // hasil = 5 + 7 = 12
        System.out.println("Hasil: " + hasil); // 12
        System.out.println("nilai akhir: " + nilai); // 7

        // - Kembalikan nilai ke 5, hitung secara terpisah untuk keamanan
        nilai = 5;
        System.out.println("\n=== Hitung: --nilai + nilai-- (DIPERBAIKI) ===");
        System.out.println("nilai awal: " + nilai); // 5

        // CARA YANG BENAR: hitung satu per satu untuk menghindari error
        int pertama = --nilai;  // nilai jadi 4, pertama = 4
        System.out.println("--nilai menghasilkan: " + pertama + ", nilai sekarang: " + nilai);

        int kedua = nilai--;    // kedua = 4, nilai jadi 3
        System.out.println("nilai-- menghasilkan: " + kedua + ", nilai sekarang: " + nilai);

        int ouput = pertama + kedua; // 4 + 4 = 8
        System.out.println("Hasil akhir: " + hasil); // 8
        System.out.println("nilai akhir: " + nilai); // 3

        // CATATAN: Menulis --nilai + nilai-- dalam satu baris bisa berbahaya
        // karena tidak jelas kapan masing-masing operasi terjadi!

        // Latihan 9: Pakai dengan fungsi Math.max
        // - Bikin 'skor' isi 10
        int skor = 10;

        // - Hitung Math.max dengan ++skor
        System.out.println("\n=== Pakai dengan fungsi ===");
        System.out.println("skor awal: " + skor); // 10
        int max1 = Math.max(++skor, 12); // ++skor jadi 11, Math.max(11, 12) = 12
        System.out.println("Math.max(++skor, 12): " + max1); // 12
        System.out.println("skor sekarang: " + skor); // 11

        // - Kembalikan skor ke 10, hitung Math.max dengan skor++
        skor = 10;
        System.out.println("\nskor dikembalikan ke: " + skor); // 10
        int max2 = Math.max(skor++, 12); // skor++ dapat 10, Math.max(10, 12) = 12
        System.out.println("Math.max(skor++, 12): " + max2); // 12
        System.out.println("skor sekarang: " + skor); // 11

        // PERBEDAAN SEDERHANA:
        // ++skor: tambah skor dulu jadi 11, baru pakai dalam Math.max
        // skor++: pakai skor (10) dulu dalam Math.max, baru tambah skor
    }
}