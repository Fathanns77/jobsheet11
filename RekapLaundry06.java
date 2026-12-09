import java.util.Scanner;

public class RekapLaundry06 {

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  " + hari[j] + " : ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        System.out.println("\n=======================================================================================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-9s", h);
        }
        System.out.println("\n=======================================================================================");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-9d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=======================================================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxBerat) {
                maxBerat = total;
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxTertinggi]
                + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN LAUNDRY SELAMA 6 HARI ===");
        int totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.printf("%-15s (%3d kg) : Rp%,d%n", layanan[i], beratLayanan, pendapatanLayanan);
        }
        System.out.println("----------------------------------------");
        System.out.printf("Total Pendapatan Keseluruhan : Rp%,d%n", totalPendapatan);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari);
        tampilTabel(data, layanan, hargaPerKg, hari);

        System.out.println();
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk                       : " + hari[idxSibuk]);

        hitungPendapatan(data, layanan, hargaPerKg);
    }
}