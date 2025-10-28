import java.util.Scanner;

public class hitungKomisi {
    public static void main(String[] args) {
        
        double penjualan, komisi;
        double Batas = 500000;
        double komisiSatu = 0.10;
        double komisiDua = 0.15;

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan total penjualan (Rp): ");
        penjualan = sc.nextDouble();

        if (penjualan <= Batas) {
            //Bila penjualan <= 500.000
            komisi = penjualan * komisiSatu;
        } else {
            //Bila penjualan > 500.000
            double komisiAwal = Batas * komisiSatu;
            double sisaPenjualan = penjualan - Batas;
            double komisiSisa = sisaPenjualan * komisiDua;
            
            komisi = komisiAwal + komisiSisa;
        }

        System.out.println("Total komisi yang diterima: " + komisi);
        
        sc.close();
    }
}