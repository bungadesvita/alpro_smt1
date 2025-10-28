import java.util.Scanner;

public class indeksPrestasi {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int totalSks = 0;
        double totalBobot = 0.0;
        double ip = 0.0;
        String lagi;

        do {
            System.out.print("Masukkan nama mata kuliah: ");
            String namaMatkul = scan.nextLine(); 

            System.out.print("Masukkan besar SKS: ");
            int sks = scan.nextInt(); 
            scan.nextLine(); 

            System.out.print("Masukkan nilai indeks (A, AB, B, BC, C, D, E): ");
            String nilaiIndeks = scan.nextLine().toUpperCase(); 
            
            double angkaMutu = 0.0;
            switch (nilaiIndeks) {
                case "A":
                    angkaMutu = 4.0;
                    break;
                case "AB": 
                    angkaMutu = 3.5;
                    break;
                case "B":
                    angkaMutu = 3.0; 
                    break;
                case "BC":
                    angkaMutu = 2.5; 
                    break;
                case "C":
                    angkaMutu = 2.0; 
                    break;
                case "D":
                    angkaMutu = 1.0;
                    break;
                case "E":
                    angkaMutu = 0.0;
                    break;
                default:
                    System.out.println("nilai indeks tidak valid, SKS tidak dihitung.");
                    sks = 0;
                    break;
            } 

            totalBobot += (sks * angkaMutu);
            totalSks += sks;

            System.out.print("Input mata kuliah lagi [Y/N]? :");
            lagi = scan.next();
            scan.nextLine(); 

        } while (lagi.equalsIgnoreCase("Y")); 

        if (totalSks > 0) {
            ip = totalBobot / totalSks;
        }

        System.out.println("-------------------------------------");
        System.out.println("Total SKS anda: " + totalSks);
        System.out.println("Total bobot ( SKS x angka mutu): " + totalBobot);
        System.out.printf("IP anda: %.2f\n", ip);

        scan.close(); 
    }
}