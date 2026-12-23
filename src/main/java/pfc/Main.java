package pfc;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu de pierre-feuille-ciseaux contre l'ordinateur.
 */
public class Main {

    static final String[] COUPS = {"Pierre", "Feuille", "Ciseaux"};
    static final int POINTS_POUR_GAGNER = 3;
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

    // Joue un match : le premier a POINTS_POUR_GAGNER points l'emporte
    static boolean jouerMatch() {
        int scoreJoueur = 0;
        int scoreOrdi = 0;
        while (scoreJoueur < POINTS_POUR_GAGNER && scoreOrdi < POINTS_POUR_GAGNER) {
            int resultat = jouerManche();
            if (resultat == 1) {
                scoreJoueur++;
            } else if (resultat == 2) {
                scoreOrdi++;
            }
            System.out.println("Score : toi " + scoreJoueur + " - " + scoreOrdi + " ordinateur");
            System.out.println();
        }
        boolean victoire = scoreJoueur > scoreOrdi;
        System.out.println(victoire ? "Bravo, tu gagnes le match !" : "Perdu, l'ordinateur gagne le match.");
        return victoire;
    }

    static void afficherRegles() {
        System.out.println("La pierre bat les ciseaux, les ciseaux battent la feuille,");
        System.out.println("la feuille bat la pierre. Premier a " + POINTS_POUR_GAGNER + " points !");
    }

    public static void main(String[] args) {
        int matchsJoues = 0;
        int matchsGagnes = 0;
        int choix;
        do {
            System.out.println();
            System.out.println("=== Pierre - Feuille - Ciseaux ===");
            System.out.println("1. Jouer un match");
            System.out.println("2. Voir les regles");
            System.out.println("3. Voir les statistiques");
            System.out.println("4. Quitter");
            choix = lireEntier("Ton choix : ", 1, 4);

            if (choix == 1) {
                matchsJoues++;
                if (jouerMatch()) {
                    matchsGagnes++;
                }
            } else if (choix == 2) {
                afficherRegles();
            } else if (choix == 3) {
                System.out.println("Matchs joues : " + matchsJoues + ", gagnes : " + matchsGagnes);
            }
        } while (choix != 4);
        System.out.println("A bientot !");
    }
}
