import java.util.ArrayList;
import java.util.List;

public class TennisGame {

    private static final String[] TENNIS_SCORES = {"0", "15", "30", "40"};
    private static final int MIN_POINTS_TO_WIN = 4;
    private static final int MIN_ADVANTAGE = 2;

    public List<String> computeScore(String sequence) {
        int pointsA = 0;
        int pointsB = 0;

        List<String> results = new ArrayList<>();

        for (char pointWinner : sequence.toCharArray()) {
            if (pointWinner == 'A') {
                pointsA++;
            } else if (pointWinner == 'B') {
                pointsB++;
            } else {
                throw new IllegalArgumentException("Invalid player: " + pointWinner);
            }

            String score = getScore(pointsA, pointsB);
            results.add(score);

            if (isGameWon(pointsA, pointsB)) {
                break;
            }
        }

        return results;
    }

    private String getScore(int pointsA, int pointsB) {
        if (isGameWon(pointsA, pointsB)) {
            return pointsA > pointsB
                    ? "Player A wins the game"
                    : "Player B wins the game";
        }

        if (pointsA >= 3 && pointsB >= 3) {
            if (pointsA == pointsB) {
                return "Deuce";
            }

            return pointsA > pointsB
                    ? "Advantage Player A"
                    : "Advantage Player B";
        }

        return "Player A : " + TENNIS_SCORES[pointsA]
                + " / Player B : " + TENNIS_SCORES[pointsB];
    }

    private boolean isGameWon(int pointsA, int pointsB) {
        return (pointsA >= MIN_POINTS_TO_WIN || pointsB >= MIN_POINTS_TO_WIN)
                && Math.abs(pointsA - pointsB) >= MIN_ADVANTAGE;
    }
}