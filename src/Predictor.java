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

        int homeScore = (int) Math.round(projectedHomeScore);
        int awayScore = (int) Math.round(projectedAwayScore);

        return null;
        }
}
