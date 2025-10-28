import java.util.Scanner;

public class Keliling{

 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  int sisi1,sisi2,sisi3,keliling;
  System.out.print("Masukkan sisi pertama: ");
  sisi1=sc.nextInt();
  System.out.print("Masukkan sisi kedua: ");
  sisi2=sc.nextInt();
  System.out.print("Masukkan sisi ketiga: ");
  sisi3=sc.nextInt();
  sc.close();
  keliling=sisi1+sisi2+sisi3;
  System.out.println("Penjumlahan ketiga sisi=" +keliling);
 }
}