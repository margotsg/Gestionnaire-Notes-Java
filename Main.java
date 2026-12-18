import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        System.out.println("Bienvenue dans le gestionnaire de notes !");
        System.out.print("Combien de notes souhaitez-vous saisir ? ");
        int nombre = clavier.nextInt();

        double[] notes = new double[nombre];

        for (int i = 0; i < nombre; i++) {
            System.out.print("Saisir la note " + (i + 1) + " : ");
            notes[i] = clavier.nextDouble();
        }

        System.out.println("Notes enregistrees avec succes !");
        clavier.close();
    }
}