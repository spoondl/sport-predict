# sport-predict
Java-based sport matchup predictor program that analyzes current-season team statistics and previous results to generate projected scores and winners for NBA and NFL matchups

# The Problem
I like following sports (especially football and basketball) and predicting game outcomes, but comparing team performances and power rankings across multiple different sources can be both frustrating and annoying. I want a more organized and efficient way to evaluate upcoming matchups and use available data to make score predictions for any game between two NBA or NFL teams. This can also be used for making more informed predictions for gambling purposes.

# How it Works
![System diagram](docs/system-diagram.png)
The program allows users to select any two teams and generates a projected score and winner based on their current-season form.

1. `scripts/update.sh` downloads the current NFL and NBA standings from ESPN's free public API with `curl`, converts the JSON to CSV with `jq`, and saves it to `data/teams.csv`. If download fails, existing file is left unchanged.
2. `scripts/run.sh` compiles the Java code and runs the menu.
3. User picks a home team and an away team. `Predictor.java` compares each team's offense and defense to the league average, then adds a home-field edge, and projects a score for each team.
4. The projected scores are turned into a win chance using the Pythagorean expectation formula, with a different exponent for NFL and NBA.
5. Every prediction is saved to `data/predictions.csv`. You can also enter real game results, which update both teams' records and are saved to `data/games.csv`.

# Tech Stack
Languages: Java, Bash.
Libraries: java.io, java.util, and java.time.
External Tools: Git, GitHub, VS Code, and Git Bash.
Data Source: ESPN public standings API (no key neccesary)
Data Storage: CSV files for relevant team history.
Future Integrations: Sports statistic APIs and JSON parsing tools such as curl and jq.

# Setup

### Requirements
- **Java 17 or newer** (check with `java -version`)
- **Git**
- **A bash terminal:** Git Bash on Windows; the built-in terminal on Mac/Linux
- **jq** (only needed to refresh the stats)
  - Windows: `winget install jqlang.jq`
  - Mac: `brew install jq`
  - Ubuntu: `sudo apt install jq`

### 1. Clone the repository
```bash
git clone https://github.com/spoondl/sport-predict.git
cd sport-predict
```

### 2. Run the application
```bash
./scripts/run.sh
```
This compiles the Java code and starts the program. The repo already includes recent stats, so it works right away.

### 3. (Optional) Get the latest stats
```bash
./scripts/update.sh
```

<br>

# Usage

1. Run `./scripts/run.sh`
2. Choose **1** to view all teams and their stats
3. Choose **2** to predict a matchup
4. Enter the number of the **home** team, then the **away** team
5. Read the projected score, predicted winner, and win chance

### Example


```
$ ./scripts/update.sh
Updated data/teams.csv with 62 teams.
```


```
$ ./scripts/run.sh
================================
Welcome to the Sports Predictor!
================================

1. View teams
2. Predict a matchup
3. Add a game result
4. View a team's game history
5. Quit
Choose an option: 2

 ...
27. Dallas Cowboys           NFL    5- 7-0  PF/G  31.3  PA/G  29.3  Diff  +2.0
 ...
29. Tampa Bay Buccaneers     NFL    3- 7-0  PF/G  22.3  PA/G  20.9  Diff  +1.4
 ...
Select HOME team: 29
Select AWAY team: 27

Analyzing matchup...

Dallas Cowboys (away): 28
Tampa Bay Buccaneers (home): 29

Predicted Winner: Tampa Bay Buccaneers (53% chance)
================================
```

<br>
# Roadmap

- [x] Team database with wins, losses, points for/against, and point differential
- [x] Select two teams and predict a score, winner, and win chance
- [x] Save game results and predictions to CSV files
- [x] Pull current NFL and NBA stats automatically from the ESPN API
- [ ] Incorporate weekly power rankings into the prediction algorithm
- [ ] Track prediction accuracy by comparing predictions to real results
- [ ] Head-to-head analysis using previous games between the chosen teams
- [ ] Support NCAA football and basketball

# Demo
[Video walkthrough](https://youtu.be/AJKvwq0DI_E)

# Author
Sarosh Poondla
github.com/spoondl
