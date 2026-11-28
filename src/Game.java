import java.time.LocalDate;
public class Game {
    private final LocalDate date;
    private final String awayTeam;
    private final String homeTeam;
    private final String league;
    private final int awayScore;
    private final int homeScore;
    
    public Game(LocalDate date, String awayTeam, String homeTeam, String league, int awayScore, int homeScore) {
        this.date = date;
        this.awayTeam = awayTeam;
        this.homeTeam = homeTeam;
        this.league = league;
        this.awayScore = awayScore;
        this.homeScore = homeScore;
    }
    public LocalDate getDate() {
        return date;
    }

    public boolean involvesTeam(String teamName) {
        return awayTeam.equals(teamName) || homeTeam.equals(teamName);
    }

    public String getWinner() {
        if (awayScore > homeScore) {
            return awayTeam;
        } else if (homeScore > awayScore) {
            return homeTeam;
        } else {
            return "Tie";
        }
    }

    public String toCSV() {
        return date + "," + awayTeam + "," + homeTeam + "," + league + "," + awayScore + "," + homeScore;
    }

    @Override
    public String toString() {
        return date + " " + awayTeam + " (" + awayScore + ") @ " + homeTeam + " (" + homeScore + ") - " + league;
    }
}
