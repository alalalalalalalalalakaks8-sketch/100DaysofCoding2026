import java.util.Scanner;

public class App {
    static int a(int b) {
        if (b <= 1) {
            return b;
        } else {
            return a(b - 1) + a(b - 2);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("N: ");
        int a = in.nextInt();

        System.out.print("Deret: ");
        for (int i = 0; i < a; i++) {
            System.out.print(a(i) + " ");
        }
    }
}
