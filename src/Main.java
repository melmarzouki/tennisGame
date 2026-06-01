public class Main {

    public static void main(String[] args) {
        TennisGame game = new TennisGame();

        System.out.println("Simulation de la première partie : ");
        for (String score : game.computeScore("ABABAA")) {
            System.out.println(score);
        }

        System.out.println("\nSimulation d'une autre partie avec Deuce:");
        for (String score : game.computeScore("ABABABABAA")) {
            System.out.println(score);
        }
    }
}