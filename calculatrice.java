import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nombre 1 :");
        double num1 = scanner.nextDouble();

        System.out.println("Opération (+, -, *, /) :");
        char op = scanner.next().charAt(0);

        System.out.println("Nombre 2 :");
        double num2 = scanner.nextDouble();

        double resultat = 0;
        switch(op) {
            case '+': resultat = num1 + num2; break;
            case '-': resultat = num1 - num2; break;
            case '*': resultat = num1 * num2; break;
            case '/': 
                if(num2 != 0) resultat = num1 / num2;
                else System.out.println("Erreur : division par 0 !");
                break;
            default: System.out.println("Opération invalide !");
        }

        if (op == '+' || op == '-' || op == '*' || (op == '/' && num2 != 0)) {
            System.out.println(num1 + " " + op + " " + num2 + " = " + resultat);
        }

        scanner.close();
    }
}