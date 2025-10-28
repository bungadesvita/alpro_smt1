public class ContohVariabel {

    static int A;
    static int B;
    static int T;

    public static void tambah() {
        int A;
        int B;
        int T;

        A = 0;
        B = 0;

        T = A + B;
    }

    public static void main(String[] args) {
        
        A = 5;
        B = 2;
        
        tambah();

        System.out.println("T = " + T);
    }
}