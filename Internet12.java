import java.util.Scanner;

public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
    double total = 0;
    int jumlahBerhasil = hasilUji.length - jumlahGagal;

    for (double nilai : hasilUji) {
        total += nilai;
    }

    if (jumlahBerhasil == 0) {
        return 0;
    }
    return total / jumlahBerhasil;
}

public static String tentukanStatus(double rata2) {
    if (rata2 >= 20) {
        return "LAYAK";
    } else {
        return "TIDAK LAYAK";
    }
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double[] hasilUji = new double[5];
    int jumlahGagal = 0;
    for (int i = 0; i < 5; i++) {
        System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
        hasilUji[i] = sc.nextDouble();
        if (hasilUji[i] == 0) {
            jumlahGagal++;
        }
    }
    double rata2 = hitungRataRata(hasilUji, jumlahGagal);
    String status = tentukanStatus(rata2);

    System.out.println("Jumlah uji gagal: " + jumlahGagal);
    System.out.println("Rata-rata uji berhasil: " + rata2);
    System.out.println("Status: " + status);
}