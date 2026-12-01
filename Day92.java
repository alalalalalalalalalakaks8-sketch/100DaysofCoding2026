import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka koma: ");
        double a = in.nextDouble();

        System.out.println("ceil: " + Math.ceil(a));
        System.out.println("floor: " + Math.floor(a));
        System.out.println("round: " + Math.round(a));
    }
}
