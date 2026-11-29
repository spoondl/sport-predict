import java.util.List;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
/*
 * DataStore class to manage the storage and retrieval of prediction data. Reads and Writes the
 * CSV files in data/ directory.
 */
public class DataStore {
    private static final String TEAMS_FILE = "data/teams.csv";
    private static final String PREDICTIONS_FILE = "data/predictions.csv";
    private static final String GAMES_FILE = "data/games.csv";
    
    private static final String TEAMS_HEADER = "league,team,wins,losses,ties,pointsFor,pointsAgainst";
    private static final String GAMES_HEADER = "date,away,home,league,awayScore,homeScore";
    private static final String PREDICTIONS_HEADER = "date,home,away,homeScore,awayScore,winner,winChance";

    public static List<Team> loadTeams() {
        List<Team> teams = new ArrayList<>();
        for (String[] row : readRows(TEAMS_FILE, 7)) {
            try {
                teams.add(new Team(row[1], row[0],
                        Integer.parseInt(row[2]), Integer.parseInt(row[3]), Integer.parseInt(row[4]),
                        Integer.parseInt(row[5]), Integer.parseInt(row[6])));
            } catch (NumberFormatException e) {
                System.out.println("Warning: skipping bad row in " + TEAMS_FILE + ": " + String.join(",", row));
            }
        }
        return teams;
    }
    public static List<Game> loadGames() {
        List<Game> games = new ArrayList<>();
        for (String[] row : readRows(GAMES_FILE, 6)) {
            try {
                games.add(new Game(LocalDate.parse(row[0]), row[1], row[2], row[3],
                        Integer.parseInt(row[4]), Integer.parseInt(row[5])));
            } catch (NumberFormatException | DateTimeParseException e) {
                System.out.println("Warning: skipping bad row in " + GAMES_FILE + ": " + String.join(",", row));
            }
        }
        return games;
    }
    /** Rewrites a team's file after game results */
    public static void saveTeams(List<Team> teams) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TEAMS_FILE))) {
            pw.println(TEAMS_HEADER);
            for (Team team : teams) {
                pw.println(team.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error: could not save to " + TEAMS_FILE + ": " + e.getMessage());
        }
    }
    /** Appends a new game to the games file */
    public static void appendGame(Game game) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(GAMES_FILE, true))) {
            pw.println(game.toCSV());
        } catch (IOException e) {
            System.out.println("Error: could not append to " + GAMES_FILE + ": " + e.getMessage());
        }
    }
    /** Appends a new prediction to the predictions file */
    public static void appendPrediction(Prediction prediction) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PREDICTIONS_FILE, true))) {
            pw.println(prediction.toCSV());
        } catch (IOException e) {
            System.out.println("Error: could not append to " + PREDICTIONS_FILE + ": " + e.getMessage());
        }
    }

    /**
     * Returns every row with data, with expected # of columns.
     * Skips header row, and returns empty list if file not found or error reading (to avoid crashes).
     */
    public static List<String[]> readRows(String filename, int expectedColumns) {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean isFirstLine = true;
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; // Used to skip header
                    continue;
                }
                String[] columns = line.split(",");
                if (columns.length == expectedColumns) {
                    rows.add(columns);
                } else {
                    System.out.println("Error: skipping bad row in " + filename + ": " + line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: file not found: " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file " + filename + ": " + e.getMessage());
        }
        return rows;
    }

}
