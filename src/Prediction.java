import java.time.LocalDate;

public class Prediction {
    private LocalDate date;
    private final Team homeTeam;
    private final Team awayTeam;
    private final int homeScore;
    private final int awayScore;
    private final double homeWinProbability;

    public Prediction(LocalDate date, Team homeTeam, Team awayTeam, int homeScore, int awayScore, double homeWinProbability) {
        this.date = date;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.homeWinProbability = homeWinProbability;
    }

    public LocalDate getDate() {
        return date;
    }
    public Team getHomeTeam() {
        return homeTeam;
    }
    public Team getAwayTeam() {
        return awayTeam;
    }
    public int getHomeScore() {
        return homeScore;
    }
    public int getAwayScore() {
        return awayScore;
    }
    public String getWinner() {
        if (homeScore > awayScore) {
            return homeTeam.getName();
        } else if (awayScore > homeScore) {
            return awayTeam.getName();
        } else {
            return "Tie";
        }
    }
    public double getHomeWinProbability() {
        double chance = homeScore > awayScore ? homeWinProbability : 1 - homeWinProbability;
        return (int) Math.round(chance * 100);
    }
    public String toCSV() {
        return date + "," + homeTeam.getName() + "," + awayTeam.getName() + "," + homeScore + "," + awayScore + "," + getWinner() + "," + getHomeWinProbability() + "% chance";
    }
    @Override
    public String toString() {
            return awayTeam.getName() + " (away): " + awayScore + "\n" + homeTeam.getName() + " (home): " + homeScore + "\n\n"
                + "Predicted Winner: " + getWinner() + " (" + getHomeWinProbability() + "% chance)";
    }
}
