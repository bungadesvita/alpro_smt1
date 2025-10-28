import java.util.Scanner;

public class Luas{

 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  float phi,r,luas;
  phi=3.14f;

  System.out.print("Masukkan r: ");
  r=sc.nextFloat();
 
  sc.close();
  luas=phi*r*r;
  System.out.println("Luas lingkaran =" +luas);
 }
}