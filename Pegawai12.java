import java.util.Scanner;

public class Pegawai12 {


    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }


    public static String tentukanStatusLembur(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = input.nextInt();
        input.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

  
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = input.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jamKerja[i][j] = input.nextInt();

         
                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = input.nextInt();
                }
            }
            input.nextLine();
        }

   
        int[] totalPerHari = new int[5];

        System.out.println();
        System.out.println("=== REKAP PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                totalJam = totalJam + jamKerja[i][j];
                totalPerHari[j] = totalPerHari[j] + jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("Nama          : " + nama[i]);
            System.out.println("Jam terbanyak : " + jamTerbanyak);
            System.out.println("Total jam     : " + totalJam);
            System.out.println("Status        : " + status);
            System.out.println();
        }


        int indeksHariTertinggi = 0;

        System.out.println("=== TOTAL JAM KERJA PER HARI ===");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + " : " + totalPerHari[j] + " jam");

            if (totalPerHari[j] > totalPerHari[indeksHariTertinggi]) {
                indeksHariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: hari ke-" + (indeksHariTertinggi + 1));

        input.close();
    }
}