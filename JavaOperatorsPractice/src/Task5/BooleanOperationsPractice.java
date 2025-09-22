package Task5;

public class BooleanOperationsPractice {
    public static void main(String[] args) {

        // ===== DASAR BOOLEAN =====
        System.out.println("=== DASAR BOOLEAN ===");

        // AND (&&)
        boolean isLoggedIn = true;
        boolean hasPermission = false;
        System.out.println("Akses admin? " + (isLoggedIn && hasPermission));

        // Kombinasi AND
        System.out.println("true && true  = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false= " + (false && false));

        // OR (||)
        boolean isWeekend = false;
        boolean isHoliday = true;
        System.out.println("\nHari libur? " + (isWeekend || isHoliday));

        // Kombinasi OR
        System.out.println("true || true  = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false= " + (false || false));

        // NOT (!)
        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("\nCerah? " + isSunny);
        System.out.println("!(!isRaining) = " + (!(!isRaining)));
        System.out.println("!(5 > 3) = " + !(5 > 3));

        // ===== GABUNGAN BOOLEAN =====
        System.out.println("\n=== GABUNGAN BOOLEAN ===");

        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        System.out.println("Outstanding? " + (attendanceGood && gradesHigh && behaviorGood));
        System.out.println("Memuaskan? " + (attendanceGood && (gradesHigh || behaviorGood)));
        System.out.println("Perlu perbaikan? " + (!attendanceGood || !behaviorGood));

        // ===== APLIKASI =====
        System.out.println("\n=== APLIKASI ===");

        // Sistem akses
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean accessDenied = !(normalAccess || emergencyAccess);

        System.out.println("Akses normal? " + normalAccess);
        System.out.println("Akses darurat? " + emergencyAccess);
        System.out.println("Akses ditolak? " + accessDenied);

        // Cuaca
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);

        System.out.println("\nCuaca bagus? " + goodWeather);
        System.out.println("Perlu payung? " + needUmbrella);
        System.out.println("Jalan berbahaya? " + dangerousRoad);

        // ===== SHORT-CIRCUIT =====
        System.out.println("\n=== SHORT-CIRCUIT ===");

        int a = 5;
        int b = 0;

        // Aman dari pembagian nol
        System.out.println("(b != 0) && (a / b > 2) = " + ((b != 0) && (a / b > 2)));
        System.out.println("(b == 0) || (a / b > 2) = " + ((b == 0) || (a / b > 2)));

        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // AND: bagian kanan tidak dicek karena kiri false
        System.out.println("\nexpensiveCheck1 && expensiveCheck2 = " + (expensiveCheck1 && expensiveCheck2));

        // OR: bagian kanan tidak dicek karena kiri true
        System.out.println("expensiveCheck2 || expensiveCheck1 = " + (expensiveCheck2 || expensiveCheck1));
    }
}
