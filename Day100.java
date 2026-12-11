import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int q = 100 - a;

        if (a == 100) {
            System.out.println("SELAMAT! KAMU TELAH MENYELESAIKAN 100 DAYS OF CODING!");
            System.out.println("Seratus hari bukan akhir, tetapi awal perjalananmu sebagai programmer.");
            System.out.println("Teruslah belajar, teruslah berkarya, dan jangan pernah berhenti membuat kode!");
        } else {
            System.out.println("TETAP SEMANGAT! TINGGAL " + q + " HARI LAGI.");
        }
    }
}
