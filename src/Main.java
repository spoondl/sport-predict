import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
public class Main {
    private final static Scanner input = new Scanner(System.in);
    private final static String LINE = "================================";

    public static void main(String[] args) {
        List<Team> teams = DataStore.loadTeams();
        System.out.println(LINE);
        System.out.println("Welcome to the Sports Predictor!");
        System.out.println(LINE);
        if (teams.size() < 2) {
            System.out.println("Not enough teams to predict a game. Please add more teams.");
            return;
        }
        while (true) {
            System.out.println();
            System.out.println("1. View teams");
            System.out.println("2. Predict a matchup");
            System.out.println("3. Add a game result");
            System.out.println("4. View a team's game history");
            System.out.println("5. Quit");
            int choice = readInt("Choose an option: ", 1, 5);

            switch (choice) {
                case 1 -> printTeams(teams);
                case 2 -> predictMatchup(teams);
                case 3 -> addGameResult(teams);
                case 4 -> showHistory(teams);
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }

    }
    private static void printTeams(List<Team> teams) {
        System.out.println();
        for (int i = 0; i < teams.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, teams.get(i));
        }
    }
    private static void predictMatchup(List<Team> teams) {
        Team[] pair = chooseHomeAndAway(teams);
        if (pair == null) return;
        Team home = pair[0];
        Team away = pair[1];

        if (home.getGamesPlayed() == 0 || away.getGamesPlayed() == 0) {
            System.out.println("Both teams need at least one game played to make a prediction.");
            return;
        }

        System.out.println("\nAnalyzing matchup...\n");
        Prediction prediction = Predictor.predict(home, away, teams);
        System.out.println(prediction);
        System.out.println(LINE);
        DataStore.appendPrediction(prediction);
    }
    private static void addGameResult(List<Team> teams) {
        Team[] pair = chooseHomeAndAway(teams);
        if (pair == null) return;
        Team home = pair[0];
        Team away = pair[1];

        int awayScore = readInt(away.getName() + " (away) score: ", 0, 300);
        int homeScore = readInt(home.getName() + " (home) score: ", 0, 300);

        home.recordGame(homeScore, awayScore);
        away.recordGame(awayScore, homeScore);

        Game game = new Game(LocalDate.now(), away.getName(), home.getName(),
                home.getLeague(), awayScore, homeScore);
        DataStore.appendGame(game);
        DataStore.saveTeams(teams);
        System.out.println("Saved: " + game);
    }
    private static void showHistory(List<Team> teams) {
        printTeams(teams);
        Team team = teams.get(readInt("Select a team: ", 1, teams.size()) - 1);
        System.out.println("\nGames for " + team.getName() + ":");
        boolean found = false;
        for (Game game : DataStore.loadGames()) {
            if (game.involvesTeam(team.getName())) {
                System.out.println("  " + game);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No games recorded yet.");
        }
    }
    /**
     * Has the user pick a home team and an away team from the same league.
     * Returns null (after explaining why) if the pair is not allowed (league or same team).
     */
    private static Team[] chooseHomeAndAway(List<Team> teams) {
        printTeams(teams);
        Team home = teams.get(readInt("Select HOME team: ", 1, teams.size()) - 1);
        Team away = teams.get(readInt("Select AWAY team: ", 1, teams.size()) - 1);

        if (home == away) {
            System.out.println("Error: Please pick two different teams.");
            return null;
        }
        if (!home.getLeague().equals(away.getLeague())) {
            System.out.println("Error: Teams must be in the same league");
            return null;
        }
        return new Team[] {home, away};
    }
    /** Keeps asking until the user types a whole number between min and max. */
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNextLine()) {
                System.out.println("\nNo more input. Exiting.");
                System.exit(0);
            }
            String text = input.nextLine().trim();
            try {
                int value = Integer.parseInt(text);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}
