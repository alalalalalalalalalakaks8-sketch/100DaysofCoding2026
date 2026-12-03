import java.util.Scanner;

public class App {
    static void a(int[] b) {
        for (int i = 0; i < b.length; i++) {
            if (b[i] >= 70) {
                System.out.println(b[i] + " Lulus");
            } else {
                System.out.println(b[i] + " Tidak Lulus");
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Total matkul: ");
        int a = in.nextInt();
        int[] b = new int[a];
        for (int i = 0; i < a; i++) {
            System.out.print("Nilai Matkul ke-" + i + ": ");
            b[i] = in.nextInt();
        }
        a(b);
    }
}
