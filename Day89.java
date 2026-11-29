import java.util.Scanner;

public class App {

    static int a(int[] b, int c) {
        for (int i = 0; i < b.length; i++) {
            if (b[i] == c) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = {5, 8, 12, 20};

        System.out.print("Cari angka: ");
        int b = in.nextInt();

        int c = a(a, b);
        System.out.println("Hasil: " + c);
    }
}
