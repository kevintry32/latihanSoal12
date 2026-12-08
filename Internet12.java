import java.util.Scanner;

public class Internet12 {

    static double hitungRataRata(int[] hasil, int gagal) {
        int berhasil = hasil.length - gagal;
        if (berhasil == 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < hasil.length; i++) {
            total += hasil[i];
        }
        return (double) total / berhasil;
    }

    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] hasil = new int[5];
        int gagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = sc.nextInt();
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        double rata = hitungRataRata(hasil, gagal);
        String status = tentukanStatus(rata);

        System.out.println("Jumlah uji gagal : " + gagal);
        System.out.println("Rata-rata        : " + rata);
        System.out.println("Status           : " + status);
    }
}