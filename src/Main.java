import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        System.out.println("Bienvenue dans le gestionnaire de notes !");

        int nombre;

        do {
            System.out.print("Combien de notes souhaitez-vous saisir ? ");

            while (!clavier.hasNextInt()) {
                clavier.next();
                System.out.print("Veuillez saisir un entier : ");
            }

            nombre = clavier.nextInt();

            if (nombre <= 0) {
                System.out.println("Le nombre doit etre positif !");
            }
        } while (nombre <= 0);

        double[] notes = new double[nombre];
        double somme = 0;

        for (int i = 0; i < nombre; i++) {
            do {
                System.out.print("Saisir la note " + (i + 1) + " : ");

                while (!clavier.hasNextDouble()) {
                    clavier.next();
                    System.out.print("Veuillez saisir un nombre : ");
                }

                notes[i] = clavier.nextDouble();

                if (!(notes[i] >= 0 && notes[i] <= 20)) {
                    System.out.println("Erreur : la note doit etre comprise entre 0 et 20.");
                }
            } while (!(notes[i] >= 0 && notes[i] <= 20));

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

        String mention;

        if (moyenne >= 16) {
            mention = "Tres bien";
        } else if (moyenne >= 14) {
            mention = "Bien";
        } else if (moyenne >= 12) {
            mention = "Assez bien";
        } else if (moyenne >= 10) {
            mention = "Passable";
        } else {
            mention = "Insuffisant";
        }

        System.out.println("\n===== RESULTATS =====");
        System.out.println("Nombre de notes : " + nombre);
        System.out.printf("Moyenne : %.2f/20%n", moyenne);
        System.out.println("Note minimale : " + minimum + "/20");
        System.out.println("Note maximale : " + maximum + "/20");
        System.out.println("Mention : " + mention);

        clavier.close();
    }
}