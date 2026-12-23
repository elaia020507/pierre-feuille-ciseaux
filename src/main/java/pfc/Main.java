package pfc;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu de pierre-feuille-ciseaux contre l'ordinateur.
 */
public class Main {

    static final String[] COUPS = {"Pierre", "Feuille", "Ciseaux"};
    static Scanner clavier = new Scanner(System.in);
    static Random hasard = new Random();

    // Renvoie 0 si egalite, 1 si le joueur gagne, 2 si l'ordinateur gagne
    static int gagnant(int joueur, int ordi) {
        return (joueur - ordi + 3) % 3;
    }

    // Redemande un nombre tant que la saisie n'est pas entre min et max
    static int lireEntier(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String saisie = clavier.nextLine().trim();
            try {
                int nombre = Integer.parseInt(saisie);
                if (nombre >= min && nombre <= max) {
                    return nombre;
                }
            } catch (NumberFormatException e) {
                // la saisie n'est pas un nombre : on redemande
            }
            System.out.println("Saisie invalide : entre un nombre de " + min + " a " + max + ".");
        }
    }

    // Joue une manche et renvoie le resultat (0, 1 ou 2)
    static int jouerManche() {
        int joueur = lireEntier("Ton coup (1 = Pierre, 2 = Feuille, 3 = Ciseaux) : ", 1, 3) - 1;
        int ordi = hasard.nextInt(3);
        System.out.println("Toi : " + COUPS[joueur] + " / Ordinateur : " + COUPS[ordi]);

        int resultat = gagnant(joueur, ordi);
        if (resultat == 0) {
            System.out.println("Egalite !");
        } else if (resultat == 1) {
            System.out.println("Tu gagnes la manche !");
        } else {
            System.out.println("L'ordinateur gagne la manche !");
        }
        return resultat;
    }

    public static void main(String[] args) {
        System.out.println("=== Pierre - Feuille - Ciseaux ===");
        jouerManche();
    }
}
