import java.util.Scanner;

public class PlusPetit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nombre 1 :");
        int a = scanner.nextInt();

        System.out.println("Nombre 2 :");
        int b = scanner.nextInt();

        if (a < b) {
            System.out.println("Le plus petit est : " + a);
        } else if (b < a) {
            System.out.println("Le plus petit est : " + b);
        } else {
            System.out.println("Les nombres sont égaux : " + a);
        }

        scanner.close();
    }
}