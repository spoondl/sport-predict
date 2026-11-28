import java.time.LocalDate;

public class Prediction {
    private LocalDate date;
    private final Team team1;
    private final Team team2;
    private final int score1;
    private final int score2;

    public Prediction(LocalDate date, Team team1, Team team2, int score1, int score2) {
        this.date = date;
        this.team1 = team1;
        this.team2 = team2;
        this.score1 = score1;
        this.score2 = score2;
    }

    public LocalDate getDate() {
        return date;
    }
    public Team getTeam1() {
        return team1;
    }
    public Team getTeam2() {
        return team2;
    }
    public int getScore1() {
        return score1;
    }
    public int getScore2() {
        return score2;
    }
    public String getWinner() {
        if (score1 > score2) {
            return team1.getName();
        } else if (score2 > score1) {
            return team2.getName();
        } else {
            return "Tie";
        }
    }
    public String toCSV() {
        return date + "," + team1.getName() + "," + team2.getName() + "," + score1 + "," + score2 + "," + getWinner();
    }
    @Override
    public String toString() {
        return team1.getName() + " (" + score1 + ") vs " + team2.getName() + " (" + score2 + ") - Predicted Winner: " + getWinner();
    }
}
