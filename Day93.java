import java.util.Scanner;

public class App {
    static void a(String b, int c) {
        System.out.println("\nMy nama is: " + b);
        System.out.println("My umur : " + c);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama: ");
        String a = in.nextLine();
        System.out.print("Umur: ");
        int b = in.nextInt();
        a(a, b);
    }
}
