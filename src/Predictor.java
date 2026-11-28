import java.util.List;
public class Predictor {
    public static Prediction predict(Team home, Team away, List<Team> allTeams) {
        double leagueAverage = leagueAveragePoints(home.getLeague(), allTeams);

        double homeOffense = home.pointsForPerGame() / leagueAverage;
        double homeDefense = home.pointsAgainstPerGame() / leagueAverage;
        double awayOffense = away.pointsForPerGame() / leagueAverage;
        double awayDefense = away.pointsAgainstPerGame() / leagueAverage;

        double homeAdvantage = 1.1;
        double projectedHomeScore = homeOffense * awayDefense * leagueAverage * homeAdvantage;
        double projectedAwayScore = awayOffense * homeDefense * leagueAverage;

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
}
