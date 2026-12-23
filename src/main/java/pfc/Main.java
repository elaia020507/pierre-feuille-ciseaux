package pfc;

import java.util.Random;
import java.util.Scanner;

/**
 * Jeu de pierre-feuille-ciseaux contre l'ordinateur.
 */
public class Main {

    static final String[] COUPS = {"Pierre", "Feuille", "Ciseaux"};

    // Renvoie 0 si egalite, 1 si le joueur gagne, 2 si l'ordinateur gagne
    static int gagnant(int joueur, int ordi) {
        return (joueur - ordi + 3) % 3;
    }

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        Random hasard = new Random();

        System.out.println("=== Pierre - Feuille - Ciseaux ===");
        System.out.print("Ton coup (1 = Pierre, 2 = Feuille, 3 = Ciseaux) : ");
        int joueur = clavier.nextInt() - 1;
        int ordi = hasard.nextInt(3);

        System.out.println("Toi : " + COUPS[joueur] + " / Ordinateur : " + COUPS[ordi]);
        int resultat = gagnant(joueur, ordi);
        if (resultat == 0) {
            System.out.println("Egalite !");
        } else if (resultat == 1) {
            System.out.println("Tu gagnes !");
        } else {
            System.out.println("L'ordinateur gagne !");
        }
    }
}
