import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        System.out.println("Bienvenue dans le gestionnaire de notes !");
        System.out.print("Combien de notes souhaitez-vous saisir ? ");
        int nombre = clavier.nextInt();

        double[] notes = new double[nombre];
        double somme = 0;

        for (int i = 0; i < nombre; i++) {
            System.out.print("Saisir la note " + (i + 1) + " : ");
            notes[i] = clavier.nextDouble();
            somme = somme + notes[i];
        }

        double moyenne = somme / nombre;
        double minimum = notes[0];
        double maximum = notes[0];

        for (int i = 0; i < nombre; i++) {
            if (notes[i] < minimum) {
                minimum = notes[i];
            }

            if (notes[i] > maximum) {
                maximum = notes[i];
            }
        }

        System.out.println("Notes enregistrees avec succes !");
        System.out.printf("Moyenne : %.2f/20%n", moyenne);
        System.out.println("Note minimale : " + minimum + "/20");
        System.out.println("Note maximale : " + maximum + "/20");

        clavier.close();
    }
}