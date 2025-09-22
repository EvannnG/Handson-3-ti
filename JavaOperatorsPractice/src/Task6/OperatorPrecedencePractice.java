package Task6;

public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        // Latihan 1: Precedence aritmatika dasar
        // - Buat variabel: a = 10, b = 5, c = 2
        int a = 10, b = 5, c = 2;

        // - Hitung hasil dari: a + b * c
        // - Prediksi hasilnya terlebih dahulu, lalu hitung dan print
        // - Tambahkan komentar dengan prediksi vs hasil aktual
        System.out.println("a + b * c = " + (a + b * c)); // Prediksi: 10 + (5*2) = 20 → Hasil: 20

        // - Hitung hasil dari: (a + b) * c
        // - Bandingkan dengan hasil sebelumnya
        System.out.println("(a + b) * c = " + ((a + b) * c)); // (10 + 5) * 2 = 30

        // - Hitung hasil dari: a * b + c / 2
        // - Jelaskan urutan operasi dalam komentar
        System.out.println("a * b + c / 2 = " + (a * b + c / 2)); // (10*5)+(2/2) = 50 + 1 = 51

        // - Hitung hasil dari: a / b + c * 2
        // - Tunjukkan evaluasi step-by-step dalam komentar
        System.out.println("a / b + c * 2 = " + (a / b + c * 2)); // (10/5)+(2*2) = 2 + 4 = 6

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        // Latihan 2: Mencampur operator aritmatika dan perbandingan
        // - Buat variabel: x = 15, y = 10, z = 20
        int x = 15, y = 10, z = 20;

        // - Evaluasi: x + y > z - 5
        // - Uraikan urutan evaluasi dalam komentar
        System.out.println("x + y > z - 5 = " + (x + y > z - 5)); // (15+10) > (20-5) → 25 > 15 → true

        // - Evaluasi: x > y + z / 4
        // - Jelaskan operasi mana yang terjadi lebih dulu
        System.out.println("x > y + z / 4 = " + (x > y + z / 4)); // 20/4 dulu → 5 → 10+5=15 → 15 > 15 → false

        // - Evaluasi: (x + y) > (z - 5) && x < z
        // - Tunjukkan bagaimana tanda kurung mengubah evaluasi
        System.out.println("(x + y) > (z - 5) && x < z = " + ((x + y) > (z - 5) && x < z)); // (25 > 15) && (15 < 20) → true && true → true

        // - Buat ekspresi kompleks: x * 2 + y > z && y < x + 5
        // - Prediksi hasilnya, lalu verifikasi
        System.out.println("x * 2 + y > z && y < x + 5 = " + (x * 2 + y > z && y < x + 5)); // (15*2+10 > 20) && (10 < 20) → (40 > 20) && true → true

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        // Latihan 3: Memahami precedence operator logika
        // - Buat variabel boolean: p = true, q = false, r = true
        boolean p = true, q = false, r = true;

        // - Evaluasi: p && q || r
        // - Jelaskan mengapa && memiliki precedence lebih tinggi dari ||
        System.out.println("p && q || r = " + (p && q || r)); // (true && false) || true → false || true → true

        // - Evaluasi: p || q && r
        // - Bandingkan dengan hasil sebelumnya
        System.out.println("p || q && r = " + (p || q && r)); // true || (false && true) → true || false → true

        // - Evaluasi: !p && q || r
        // - Tunjukkan bagaimana NOT (!) memiliki precedence tertinggi
        System.out.println("!p && q || r = " + (!p && q || r)); // (!true && false) || true → false || true → true

        // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
        // - Bandingkan dengan p && q || r
        System.out.println("p && (q || r) = " + (p && (q || r))); // true && (false || true) → true && true → true

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        // Latihan 4: Menggabungkan operator aritmatika, perbandingan, dan logika
        // - Buat variabel: num1 = 25, num2 = 15, num3 = 30
        int num1 = 25, num2 = 15, num3 = 30;

        // - Evaluasi: num1 > num2 + 5 && num3 / 2 < num1
        // - Uraikan urutan evaluasi lengkap
        System.out.println("num1 > num2 + 5 && num3 / 2 < num1 = " + (num1 > num2 + 5 && num3 / 2 < num1));
        // (25 > 20) && (15 < 25) → true && true → true

        // - Evaluasi: num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        // - Tunjukkan evaluasi step-by-step
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 = "
                + (num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10));
        // (40 > 30) || ((30 - 25) < 10 && 15 > 10) → true || (true && true) → true

        // - Gunakan tanda kurung untuk memaksa evaluasi berbeda: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        // - Bandingkan hasil dan jelaskan perbedaannya
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 = "
                + ((num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10));
        // (true || true) && true → true && true → true

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        // Latihan 5: Unary operators dengan operasi lain
        // - Buat variabel: value = 8
        int value = 8;

        // - Evaluasi: ++value * 2
        // - Jelaskan operasi mana yang terjadi lebih dulu
        System.out.println("++value * 2 = " + (++value * 2)); // ++value dulu → 9 * 2 = 18

        // - Reset value ke 8, lalu evaluasi: value++ * 2
        // - Bandingkan dengan hasil sebelumnya
        value = 8;
        System.out.println("value++ * 2 = " + (value++ * 2)); // 8 * 2 = 16, value jadi 9

        // - Reset value ke 8, lalu evaluasi: 2 * ++value
        // - Amati urutan evaluasi
        value = 8;
        System.out.println("2 * ++value = " + (2 * ++value)); // 2 * 9 = 18

        // - Reset value ke 8, lalu evaluasi: -value + 10
        // - Tunjukkan bagaimana unary minus memiliki precedence tinggi
        value = 8;
        System.out.println("-value + 10 = " + (-value + 10)); // -8 + 10 = 2

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        // Latihan 6: Operator assignment dan precedence
        // - Buat variabel: a = 5, b = 10
        a = 5;
        b = 10;

        // - Evaluasi dan jelaskan: a += b * 2
        // - Tunjukkan bahwa aritmatika terjadi sebelum assignment
        a += b * 2; // a = 5 + (10*2) = 25
        System.out.println("a += b * 2 = " + a);

        // - Reset a ke 5, lalu evaluasi: a *= b + 3
        // - Jelaskan urutan evaluasi
        a = 5;
        a *= b + 3; // a = 5 * (10 + 3) = 65
        System.out.println("a *= b + 3 = " + a);

        // - Evaluasi: a = b > 5 ? b * 2 : b / 2
        // - Tunjukkan bagaimana ternary operator bekerja dengan assignment
        a = b > 5 ? b * 2 : b / 2; // 10 > 5 → true → 10 * 2 = 20
        System.out.println("a = (b > 5 ? b * 2 : b / 2) = " + a);

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        // Latihan 7: Menggunakan tanda kurung untuk mengontrol evaluasi
        // - Buat variabel: a = 8, b = 4, c = 2, d = 6
        a = 8;
        b = 4;
        c = 2;
        int d = 6;

        // - Bandingkan hasil dari: a + b * c - d dan (a + b) * (c - d)
        // - Tunjukkan langkah kalkulasi untuk keduanya
        System.out.println("a + b * c - d = " + (a + b * c - d)); // 8 + (4*2) - 6 = 8 + 8 - 6 = 10
        System.out.println("(a + b) * (c - d) = " + ((a + b) * (c - d))); // (8 + 4) * (2 - 6) = 12 * (-4) = -48

        // - Bandingkan hasil dari: a > b && c < d || a == b dan a > b && (c < d || a == b)
        // - Jelaskan bagaimana tanda kurung mengubah logika
        System.out.println("a > b && c < d || a == b = " + (a > b && c < d || a == b));
        // (8 > 4 && 2 < 6) || false → (true && true) || false → true
        System.out.println("a > b && (c < d || a == b) = " + (a > b && (c < d || a == b)));
        // (8 > 4) && (true || false) → true && true → true

        // - Buat ekspresi nested kompleks menggunakan beberapa level tanda kurung
        // - Contoh: ((a + b) * c) / (d - 2) > (a - b)
        // - Tunjukkan evaluasi step-by-step
        System.out.println("((a + b) * c) / (d - 2) > (a - b) = "
                + (((a + b) * c) / (d - 2) > (a - b)));
        // ((8 + 4) * 2) / (6 - 2) > (8 - 4)
        // (12 * 2) / 4 > 4 → 24 / 4 > 4 → 6 > 4 → true
    }
}
