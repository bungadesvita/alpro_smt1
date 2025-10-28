import java.util.Scanner;

public class sewaBungalow {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int kodeBungalow, lamaMenginap, jumlahPelanggan;
        double tarifPerMalam = 0;
        double persenPelayanan = 0;
        double biayaMenginap, biayaPelayanan, totalBiaya;
        double totalPendapatan = 0;

        System.out.print("Masukkan jumlah pelanggan: ");
        jumlahPelanggan = sc.nextInt();
        
        for (int i = 1; i <= jumlahPelanggan; i++) {
            System.out.println("--- Pelanggan ke-" + i + " ---");
            System.out.print("Masukkan Kode Bungalow (1, 2, atau 3): ");
            kodeBungalow = sc.nextInt();
            
            System.out.print("Masukkan Lama Menginap (malam): ");
            lamaMenginap = sc.nextInt();

            boolean kodeValid = true;

            switch (kodeBungalow) {
                case 1:
                    tarifPerMalam = 50000;
                    persenPelayanan = 0.30;
                    break;
                case 2:
                    tarifPerMalam = 40000;
                    persenPelayanan = 0.20;
                    break;
                case 3:
                    tarifPerMalam = 30000;
                    persenPelayanan = 0.10;
                    break;
                default:
                    System.out.println("Kode bungalow tidak valid!");
                    kodeValid = false;
                    break;
            }

            if (kodeValid) {
                // 1. Hitung Biaya Menginap
                biayaMenginap = lamaMenginap * tarifPerMalam;
                
                // 2. Hitung Biaya Pelayanan
                biayaPelayanan = persenPelayanan * biayaMenginap;
                
                // 3. Hitung Total Biaya
                totalBiaya = biayaMenginap + biayaPelayanan;
                
                // Tambahkan biaya pelanggan ini ke total pendapatan
                totalPendapatan = totalPendapatan + totalBiaya;

                System.out.println("Biaya Menginap: Rp" + biayaMenginap);
                System.out.println("Biaya Pelayanan: Rp" + biayaPelayanan);
                System.out.println("Total Biaya Pelanggan: Rp" + totalBiaya);

            } else {
                System.out.println("Data pelanggan ke-" + i + " tidak diproses.");
            }
        }

        System.out.println("Total Pendapatan Penginapan: Rp" + totalPendapatan);
        
        sc.close();
    }
}