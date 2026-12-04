import java.util.Scanner;

public class App {
    static double a(int b, int c, char d) {
        switch (d) {
            case '+':
                return b + c;
            case '-':
                return b - c;
            case '*':
                return b * c;
            case '/':
                return (double) b / c;
            case '%':
                return b % c;
            default:
                return 0;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Angka 1: ");
        int a = in.nextInt();
        System.out.print("Angka 2: ");
        int b = in.nextInt();
        System.out.print("Pilih : ");
        char c = in.next().charAt(0);

        if (c == '/') {
            System.out.println("Hasil: " + a(a, b, c));
        } else {
            System.out.println("Hasil: " + (int) a(a, b, c));
        }
    }
}
