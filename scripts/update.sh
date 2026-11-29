#!/bin/bash
# Downloads current NFL and NBA standings from ESPN public API and rewrites data/teams.csv.
# Usage: ./scripts/update.sh
cd "$(dirname "$0")/.." || exit 1

TEAMS_FILE="data/teams.csv"
HEADER="league,team,wins,losses,ties,pointsFor,pointsAgainst"

for tool in curl jq; do
    if ! command -v "$tool" > /dev/null; then
        echo "Error: $tool is not installed. Install it and try again."
        exit 1
    fi
done

# Prints one CSV row per team for the given league.
# ESPN stores each stat as {"name": "wins", "value": 9.0}, so the jq filter first
# turns the stats list into a lookup like {"wins": 9, "losses": 1, ...}.
# NBA standings have no "ties" stat, so it defaults to 0.
fetch_league() {
    local league="$1"
    local url="$2"
    local json

    if ! json=$(curl -sf --max-time 15 "$url"); then
        echo "Error: could not download $league standings (check your internet connection)." >&2
        return 1
    fi

    echo "$json" | jq -r --arg league "$league" '
        .children[].standings.entries[]
        | ([.stats[] | select(.name != null and .value != null) | {(.name): .value}] | add) as $s
        | [$league, .team.displayName, $s.wins, $s.losses, ($s.ties // 0), $s.pointsFor, $s.pointsAgainst]
        | map(if type == "number" then floor | tostring else . end)
        | join(",")'
}

# Build the new file somewhere temporary first, so a failed download
# never wipes out the teams.csv that is already there.
temp_file=$(mktemp)
echo "$HEADER" > "$temp_file"

if ! fetch_league "NFL" "https://site.api.espn.com/apis/v2/sports/football/nfl/standings" >> "$temp_file" \
   || ! fetch_league "NBA" "https://site.api.espn.com/apis/v2/sports/basketball/nba/standings" >> "$temp_file"; then
    rm -f "$temp_file"
    echo "Update cancelled. $TEAMS_FILE was not changed."
    exit 1
fi

team_count=$(( $(wc -l < "$temp_file") - 1 ))
if [ "$team_count" -lt 2 ]; then
    rm -f "$temp_file"
    echo "Error: ESPN data is invalid. $TEAMS_FILE was not changed."
    exit 1
fi

mv "$temp_file" "$TEAMS_FILE"
echo "Updated $TEAMS_FILE with $team_count teams."
