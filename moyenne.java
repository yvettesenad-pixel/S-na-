public class Resultat {
    public static void main(String[] args) {
        // Notes
        double note1 = 12;
        double note2 = 8;
        double note3 = 14;

        // Calcul moyenne
        double moyenne = (note1 + note2 + note3) / 3;

        // Résultat
        if (moyenne >= 10) {
            System.out.println("Moyenne : " + moyenne + " - Admis !");
        } else {
            System.out.println("Moyenne : " + moyenne + " - Ajourné !");
        }
    }
}