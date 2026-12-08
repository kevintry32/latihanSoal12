import java.util.Scanner;

public class NilaiMHS12 {


    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double nilaiAkhir = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return nilaiAkhir;
    }

    public static String tentukanStatus(double nilaiAkhir) {
        String status;
        if (nilaiAkhir > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {

            System.out.print("Nama mahasiswa: ");
            String nama = input.nextLine();

            double kuis;
            do {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = input.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            double uts;
            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = input.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            double uas;
            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = input.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                double tugas;
                do {
                    System.out.print("Nilai Tugas ke-" + i + " (0-100): ");
                    tugas = input.nextDouble();
                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas < 0 || tugas > 100);
                totalTugas = totalTugas + tugas;
            }
            double rataTugas = totalTugas / 5;
            input.nextLine();


            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

 
            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + nilaiAkhir);
            System.out.println("Status      : " + status);

            jumlahMahasiswa = jumlahMahasiswa + 1;
            if (status.equals("LULUS")) {
                jumlahLulus = jumlahLulus + 1;
            } else {
                jumlahTidakLulus = jumlahTidakLulus + 1;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = input.nextLine();
            System.out.println();
        } while (tambah.equalsIgnoreCase("y"));

   
        System.out.println("=== REKAP KELAS ===");
        System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        input.close();
    }
}