import java.util.Scanner;

public static double inputNilaiValid(Scanner sc, String label) {
    double nilai;
    while (true) {
        System.out.print(label + " (0-100): ");
        nilai = sc.nextDouble();
        if (nilai >= 0 && nilai <= 100) {
            return nilai;
        }
        System.out.println("Nilai tidak valid, ulangi!");
    }
}

public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
    return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
}

public static String tentukanStatus(double na) {
    if (na > 50) {
        return "LULUS";
    } else {
        return "TIDAK LULUS";
    }
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int jumlahMahasiswa = 0;
    int jumlahLulus = 0;
    int jumlahTidakLulus = 0;
    String lanjut;

    do {
        System.out.println("\nData Mahasiswa ke-" + (jumlahMahasiswa + 1));
        System.out.print("Nama: ");
        String nama = sc.nextLine();
        double kuis = inputNilaiValid(sc, "Nilai Kuis");
        double uts = inputNilaiValid(sc, "Nilai UTS");
        double uas = inputNilaiValid(sc, "Nilai UAS");
        double[] tugas = new double[5];
        double totalTugas = 0;
        for (int i = 0; i < tugas.length; i++) {
            tugas[i] = inputNilaiValid(sc, "Nilai Tugas ke-" + (i + 1));
            totalTugas += tugas[i];
        }
        double rataTugas = totalTugas / tugas.length;
        double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
        String status = tentukanStatus(na);
        jumlahMahasiswa++;
        if (status.equals("LULUS")) {
            jumlahLulus++;
        } else {
            jumlahTidakLulus++;
        }

        System.out.printf("Nilai Akhir: %.2f | Status: %s%n", na, status);

        System.out.print("Tambah mahasiswa? (y/t): ");
        lanjut = sc.next();
        sc.nextLine();
    } while (lanjut.equalsIgnoreCase("y"));
    
    System.out.println("REKAP AKHIR");
    System.out.println("Jumlah Mahasiswa   : " + jumlahMahasiswa);
    System.out.println("Jumlah Lulus       : " + jumlahLulus);
    System.out.println("Jumlah Tidak Lulus : " + jumlahTidakLulus);
}