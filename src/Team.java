public class Team {
    private final String name;
    private final String league;
    private int wins;
    private int losses;
    private int ties;
    private int pointsFor;
    private int pointsAgainst;

    public Team(String name, String league, int wins, int losses, int ties, int pointsFor, int pointsAgainst) {
        this.name = name;
        this.league = league;
        this.wins = wins;
        this.losses = losses;
        this.ties = ties;
        this.pointsFor = pointsFor;
        this.pointsAgainst = pointsAgainst;
    }

    public String getName() {
        return name;
    }

    public String getLeague() {
        return league;
    }

    public int getGamesPlayed() {
        return wins + losses + ties;
    }

    public double pointsForPerGame() {
        return getGamesPlayed() == 0 ? 0 : (double) pointsFor / getGamesPlayed();
    }

    public double pointsAgainstPerGame() {
        return getGamesPlayed() == 0 ? 0 : (double) pointsAgainst / getGamesPlayed();
    }

    public double avgPointDifferential() {
        return pointsForPerGame() - pointsAgainstPerGame();
    }

    public void recordGame(int pointsFor, int pointsAgainst) {
        this.pointsFor += pointsFor;
        this.pointsAgainst += pointsAgainst;

        if (pointsFor > pointsAgainst) {
            incrementWins();
        } else if (pointsFor < pointsAgainst) {
            incrementLosses();
        } else {
            incrementTies();
        }
    }

    public String toCSV() {
        return league +"," + name + "," + wins + "," + losses + "," + ties + "," + pointsFor + "," + pointsAgainst;
    }

    @Override
    public String toString() {
        return String.format("%-24s %-5s %2d-%2d-%d  PF/G %5.1f  PA/G %5.1f  Diff %+5.1f",
                name, league, wins, losses, ties, pointsForPerGame(), pointsAgainstPerGame(), avgPointDifferential());
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getTies() {
        return ties;
    }

    public void incrementWins() {
        wins++;
    }

    public void incrementLosses() {
        losses++;
    }

    public void incrementTies() {
        ties++;
    }
    
}