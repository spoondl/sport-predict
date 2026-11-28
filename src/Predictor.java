public class Predictor {
    public static Prediction predictGame(Game game, Team team1, Team team2) {
        double team1AvgDiff = team1.avgPointDifferential();
        double team2AvgDiff = team2.avgPointDifferential();

        int predictedScore1 = (int) Math.round((team1AvgDiff + team2AvgDiff) / 2 + 20); // Adding a base score for realism
        int predictedScore2 = (int) Math.round((team2AvgDiff + team1AvgDiff) / 2 + 20);

        return new Prediction(game.getDate(), team1, team2, predictedScore1, predictedScore2);
    }
}
