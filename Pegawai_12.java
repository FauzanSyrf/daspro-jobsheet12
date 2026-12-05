import java.util.Scanner;

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Masukan jumlah pegawai: ");
    int jumlahPegawai = sc.nextInt();
    sc.nextLine();
    String[] namaPegawai = new String[jumlahPegawai];
    int[][] jamKerja = new int [jumlahPegawai][5];

    for (int i = 0; i < jumlahPegawai; i++) {
        System.out.println("\nMasukkan nama pegawai: ");
        namaPegawai[i] = sc.nextLine();
        for (int j = 0; j < 5; j++) {
            int jam;
            while (true) {
                System.out.print("Jam kerja hari ke-"+ (j+1) +" (0-12): ");
                jam = sc.nextInt();
                if (jam < 0 || jam > 12) {
                    System.out.println("jam tidak valid, ulangi");
                }else{
                    jamKerja[i][j] = jam;
                    break;
                }
            }
        } 
        sc.nextLine();  
    }
    System.out.println("Rekap per Pegawai");
    for (int i = 0; i < jumlahPegawai; i++) {
        int totalJam = 0;
        for (int j = 0; j < 5; j++) {
            totalJam += jamKerja[i][j];
        }
        int terbanyak = cariJamTerbanyak(jamKerja[i]);
        String statusLembur = tentukanStatusLembur(totalJam);
        System.out.println(namaPegawai[i] + " : jam kerja total " + totalJam + ", jam kerja terbanyak " + terbanyak + ", status " + statusLembur);
    }
    int[] totalPerHari = new int[5];
    for (int j = 0; j < 5; j++) {
    int totalHari = 0;
        for (int i = 0; i < jumlahPegawai; i++) {
            totalHari += jamKerja[i][j];
        }
    totalPerHari[j] = totalHari;
    }
    int indeksHariTertinggi = 0;
    for (int j = 1; j < 5; j++) {
        if (totalPerHari[j] > totalPerHari[indeksHariTertinggi]) {
            indeksHariTertinggi = j;
        }
    }
    System.out.println("Rekap per Hari");
    for (int j = 0; j < 5; j++) {
        System.out.println("Total jam kerja hari ke-" + (j + 1) + ": " + totalPerHari[j]);
    }
    System.out.println("Hari dengan total jam kerja tertinggi adalah hari ke-" + (indeksHariTertinggi + 1));
}
public static int cariJamTerbanyak(int jamKerja[]){
    int terbanyak = jamKerja[0];
    for (int i = 1; i < jamKerja.length; i++) {
        if (jamKerja[i] > terbanyak) {
            terbanyak = jamKerja[i];
        }
    }
    return terbanyak;
}
public static String tentukanStatusLembur(int totalJam){
    String status;
    if (totalJam > 40) {
        status = "LEMBUR";
    }else{
        status = "TIDAK LEMBUR";
    }
    return status;
}