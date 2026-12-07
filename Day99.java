import java.util.Scanner;

public class App {
    static boolean a(int b, int c) {
        if (b <= 1) {
            return false;
        }
        if (c * c > b) {
            return true;
        }
        if (b % c == 0) {
            return false;
        }
        return a(b, c + 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("N: ");
        int a = in.nextInt();

        System.out.print("Deret: ");
        for (int i = 1; i <= a; i++) {
            if (a(i, 2)) {
                System.out.print(i + " ");
            }
        }
    }
}
