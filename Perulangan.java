import java.util.Scanner;
public class Perulangan {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
        //input data dari pengguna
        System.out.print("Masukkan nama: ");
        String nama = scan.nextLine();

        System.out.print("Jumlah item yang dibeli: ");
        int jumlahItem = scan.nextInt();
        int total=0;
        int harga=0;
        scan.nextLine();

        for(int i=1;i <= jumlahItem ;i++){
            System.out.println("Masukkan jenis item ke-" + i+": ");
            String jenis = scan.nextLine();
            System.out.print("Masukkan jumlah item ke-" + i+": ");
            int jumlah = scan.nextInt();

        if(jenis.equals("Kaos")){
            harga = jumlah * 100000;
        } else if(jenis.equals("Totebag")){
            harga = jumlah * 70000;
        } else if(jenis.equals("Gantungan kunci")){
            harga = jumlah * 25000;
        }else{
            System.out.println("Barang tidak valid");
        }
        total =total += harga;
        scan.nextLine();
        }
        System.out.println("Total harga yang harus dibayar oleh "+ nama+ "adalah : Rp "+ total);
    }
}