import java.util.Scanner;

public class HitungBalon {

    public static void main(String[] args) {
        
        // 1. Deklarasi Variabel
        int totalBola, jumlahHijau, jumlahKuning, jumlahBiru, jumlahInput;
        String warnaInput, lagi;

        // Membuat objek Scanner untuk input
        Scanner scanner = new Scanner(System.in);

        // 2. Inisialisasi (Mengatur Nilai Awal)
        totalBola = 0;
        jumlahHijau = 0;
        jumlahKuning = 0;
        jumlahBiru = 0;

        // 3. Memulai Perulangan (Do-While Loop)
        do {
            // 4. Mendapatkan Input Pengguna
            System.out.print("Masukkan warna bola [H/K/B]: ");
            warnaInput = scanner.next();

            System.out.print("Masukkan jumlah bola: ");
            jumlahInput = scanner.nextInt();

            // 5. Memproses Input
            // Menambah total bola tanpa memandang warna
            totalBola = totalBola + jumlahInput;

            // Mengecek warna dan menambah ke penghitung yang sesuai
            // Menggunakan equalsIgnoreCase agar "h" dan "H" sama-sama diterima
            if (warnaInput.equalsIgnoreCase("H")) {
                jumlahHijau = jumlahHijau + jumlahInput;
            } else if (warnaInput.equalsIgnoreCase("K")) {
                jumlahKuning = jumlahKuning + jumlahInput;
            } else if (warnaInput.equalsIgnoreCase("B")) {
                jumlahBiru = jumlahBiru + jumlahInput;
            }

            // 6. Konfirmasi Perulangan
            System.out.print("Input lagi [Y/N]? ");
            lagi = scanner.next();

        // Loop akan berlanjut jika pengguna menginput "Y" atau "y"
        } while (lagi.equalsIgnoreCase("Y"));

        // 7. Menampilkan Hasil Akhir (Setelah Loop Selesai)
        System.out.println("Total bola yang di-entry = " + totalBola);
        System.out.println("Jumlah bola berwarna HIJAU = " + jumlahHijau);
        System.out.println("Jumlah bola berwarna KUNING = " + jumlahKuning);
        System.out.println("Jumlah bola berwarna BIRU = " + jumlahBiru);

        // Menutup scanner
        scanner.close();
    }
}