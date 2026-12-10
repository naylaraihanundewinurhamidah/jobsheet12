import java.util.Scanner;

public class NilaiMhs27 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print("  Masukkan nilai " + label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("  Nilai tidak valid! Harus 0 - 100.");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTdkLulus = 0;
        String lanjut;

        System.out.println("=== REKAP NILAI AKHIR MAHASISWA ===");

        do {
            jumlahMhs++;
            System.out.println("Data Mahasiswa ke-" + jumlahMhs);
            System.out.print("  Nama Mahasiswa : ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Kuis");
            double uts = inputNilaiValid(sc, "UTS");
            double uas = inputNilaiValid(sc, "UAS");

            double[] nilaiTugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                nilaiTugas[i] = inputNilaiValid(sc, "Tugas ke-" + (i + 1));
                totalTugas += nilaiTugas[i];
            }
            double rataTugas = totalTugas / 5.0;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTdkLulus++;
            }

            System.out.printf("Nilai Akhir %s: %.2f (%s)\n", nama, nilaiAkhir, status);

            sc.nextLine();
            System.out.print("\nTambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== RINGKASAN REKAP KELULUSAN ===");
        System.out.println("Jumlah Mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah Lulus       : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus : " + jumlahTdkLulus);

        sc.close();
    }
}