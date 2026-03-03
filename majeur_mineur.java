import java.util.Scanner;

public class AgeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quel âge avez-vous ?");
        int age = scanner.nextInt();
        scanner.close();

        if (age >= 18) {
            System.out.println("Vous êtes majeur !");
        } else {
            System.out.println("Vous êtes mineur !");
        }
    }
}