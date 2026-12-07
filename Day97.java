import java.util.Scanner;

public class App {
    static void a(int b) {
        if (b == 0) {
            return; 
        }
        System.out.println(b);
        a(b - 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Angka: ");
        int a = in.nextInt();
        a(a);
    }
}
