import MineSweeperCLI.Board;
import MineSweeperCLI.Game;
import MineSweeperCLI.caseAlreadyDiscoverException;
import MineSweeperCLI.notEnoughFlagExcetion;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws notEnoughFlagExcetion, caseAlreadyDiscoverException {
        char continu = 'o';
        Scanner sc = new Scanner(System.in);
        while(continu == 'o') {
            int difficulty = 0;
            while (difficulty <= 0 || difficulty > 3) {
                System.out.println("Entrez le niveau de difficulté [1-3] \n nombre de bombe = difficulé * 10 \n taile plateau = 10*difficulté/2 x 15*diffuclté/2");
                difficulty = sc.nextInt();
                sc.nextLine();
            }

            Board ref = new Board(difficulty * 10, difficulty * 15, difficulty*10 );
            ref.generateBoard();
            int res = Game.getInstance(ref).controlGameStatement();
            while (res == 0) {
                System.out.println(Game.getInstance());
                char input = 'o';
                do {
                    System.out.println("voulez vous marquer[m/M] ou decouvrir[d/D] une case");

                    String str = sc.nextLine();
                    input = str.toLowerCase().charAt(0);

                } while (input != 'm' && input != 'd');
                int x = 0;

                do {
                    System.out.println("position sur l'axe x?");
                    x = sc.nextInt() - 1;
                    sc.nextLine();
                } while (x < 0 || x >= ref.getHeight());

                int y = 0;
                do {
                    System.out.println("position sur l'axe y?");
                    y = sc.nextInt() - 1;
                    sc.nextLine();
                } while (y < 0 || y >= ref.getLenght());

                if (input == 'm') {
                        Game.getInstance().markCase(x, y);
                } else {
                    ref.discover(x, y);
                }

                res = Game.getInstance(ref).controlGameStatement();
            }
            String message = res == -1 ? "Vous avez perdu vous aurez plus de chance la prohcaine fois" : "Félicitation";
            System.out.println(message);
            do {
                System.out.println("Voulez-vous continuer ? (o/n)");
                continu = sc.nextLine().toLowerCase().charAt(0);
            } while (continu != 'o' && continu != 'n');
            Game.restart();
        }
    }
}