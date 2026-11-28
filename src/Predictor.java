import java.util.List;
/**
 * Predictor class to predict the outcome of a game between two teams. Projects a score by
 * calculating the offensive and defensive strengths of each team relative to the league average,
 * and then applies a home advantage factor. It also calculates the probability of the home team 
 * winning using the Pythagorean expectation formula.
 */
public class Predictor {
    public static Prediction predict(Team home, Team away, List<Team> allTeams) {
        double leagueAverage = leagueAveragePoints(home.getLeague(), allTeams);

        double homeOffense = home.pointsForPerGame() / leagueAverage;
        double homeDefense = home.pointsAgainstPerGame() / leagueAverage;
        double awayOffense = away.pointsForPerGame() / leagueAverage;
        double awayDefense = away.pointsAgainstPerGame() / leagueAverage;

        double homeEdge = homeAdvantage(home.getLeague()) / 2;
        double projectedHomeScore = homeOffense * awayDefense * leagueAverage + homeEdge;
        double projectedAwayScore = awayOffense * homeDefense * leagueAverage - homeEdge;

        double homeWinProbability = pythagoreanWinChance(projectedHomeScore, projectedAwayScore, home.getLeague());

        int homeScore = (int) Math.round(projectedHomeScore);
        int awayScore = (int) Math.round(projectedAwayScore);

        if (homeScore == awayScore) {
            if (homeWinProbability >= 0.5) {
                homeScore++;
            } else {
                awayScore++;
            }
        }
        return new Prediction(home, away, homeScore, awayScore, homeWinProbability);
    }
    private static double leagueAveragePoints(String league, List<Team> allTeams) {
        double totalPoints = 0;
        int totalGames = 0;
        for (Team team : allTeams) {
            if (team.getLeague().equals(league)) {
                totalPoints += team.pointsForPerGame();
                totalGames++;
            }
        }
        return totalGames == 0 ? 0 : totalPoints / totalGames;
    }
    private static double pythagoreanWinChance(double points, double opponentPoints, String league) {
        double exponent = pythagoreanExponent(league);
        double a = Math.pow(points, exponent);
        double b = Math.pow(opponentPoints, exponent);
        return a / (a + b);
    }
    private static double pythagoreanExponent(String league) {
        switch (league) {
            case "NFL", "NCAAF":
                return 2.37;
            case "NBA":
                return 13.91;
            case "NCAAB":
                return 11.5;
            default:
                return 2.0; // Default for unknown leagues
        }
    }
    private static double homeAdvantage(String league) {
        switch (league) {
            case "NFL":
                return 1.5;
            case "NBA":
                return 2.5;
            case "NCAAF":
                return 2.5;
            case "NCAAB":
                return 3.0;
            default:
                return 0; // Default for unknown leagues
        }
    }
}
