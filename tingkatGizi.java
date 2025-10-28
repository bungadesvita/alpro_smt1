import java.util.Scanner;

public class tingkatGizi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int usia;
        double beratBadan, panjangBadan;
        String statusBerat = "Normal";
        String statusPanjang = "Normal";
        String tingkatGizi;

        System.out.print("Masukkan usia balita (1-5 bulan): ");
        usia = sc.nextInt();
        System.out.print("Masukkan berat badan (kg): ");
        beratBadan = sc.nextDouble();
        System.out.print("Masukkan panjang badan (cm): ");
        panjangBadan = sc.nextDouble();

        switch (usia) {
            case 1:
                if (beratBadan <= 2.9) {
                    statusBerat = "Under";
                } else if (beratBadan > 6.6) {
                    statusBerat = "Over";
                }
                if (panjangBadan <= 48.9) {
                    statusPanjang = "Under";
                } else if (panjangBadan > 60.6) {
                    statusPanjang = "Over";
                }
                break;
            case 2:
                if (beratBadan <= 3.8) {
                    statusBerat = "Under";
                } else if (beratBadan > 8.0) {
                    statusBerat = "Over";
                }
                if (panjangBadan <= 52.4) {
                    statusPanjang = "Under";
                } else if (panjangBadan > 64.4) {
                    statusPanjang = "Over";
                }
                break;
            case 3:
                if (beratBadan <= 4.4) {
                    statusBerat = "Under";
                } else if (beratBadan > 9.0) {
                    statusBerat = "Over";
                }
                if (panjangBadan <= 55.3) {
                    statusPanjang = "Under";
                } else if (panjangBadan > 67.6) {
                    statusPanjang = "Over";
                }
                break;
            case 4:
                if (beratBadan <= 4.9) {
                    statusBerat = "Under";
                } else if (beratBadan > 9.7) {
                    statusBerat = "Over";
                }
                if (panjangBadan <= 57.6) {
                    statusPanjang = "Under";
                } else if (panjangBadan > 70.1) {
                    statusPanjang = "Over";
                }
                break;
            case 5:
                if (beratBadan <= 5.3) {
                    statusBerat = "Under";
                } else if (beratBadan > 10.4) {
                    statusBerat = "Over";
                }
                if (panjangBadan <= 59.6) {
                    statusPanjang = "Under";
                } else if (panjangBadan > 72.2) {
                    statusPanjang = "Over";
                }
                break;
            default:
                System.out.println("Usia tidak valid (1-5 bulan).");
                sc.close();
                return;
        }

        if (statusBerat.equals("Under") && statusPanjang.equals("Under")) {
            tingkatGizi = "Kurang";
        } else if (statusBerat.equals("Over") && statusPanjang.equals("Over")) {
            tingkatGizi = "Berlebih";
        } else {
            tingkatGizi = "Normal";
        }

        System.out.println("Tingkat gizi balita: " + tingkatGizi);
        sc.close();
    }
}