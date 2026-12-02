#!/usr/bin/env bash
# Usage: ./new-day.sh <day>   — scaffolds src/aoc/DayNN.java and fetches the input if AOC_SESSION is set
set -euo pipefail
cd "$(dirname "$0")"
day=${1:?usage: ./new-day.sh <day>}
nn=$(printf "%02d" "$day")
file="src/aoc/Day$nn.java"
if [[ -e $file ]]; then
  echo "$file already exists"
else
  sed -e "s/DayXX/Day$nn/" -e "s/(NN,/($day,/" templates/DayXX.java > "$file"
  echo "Created $file"
fi
touch "inputs/day$nn-example.txt"
session=${AOC_SESSION:-$(cat .aoc-session 2>/dev/null || true)}
if [[ -n $session && ! -s inputs/day$nn.txt ]]; then
  curl -fsS -A "github.com/lawi22/advent-of-code-26" -b "session=$session" \
    "https://adventofcode.com/2026/day/$day/input" -o "inputs/day$nn.txt" \
    && echo "Fetched inputs/day$nn.txt"
elif [[ -z $session ]]; then
  echo "No session cookie: paste your input into inputs/day$nn.txt (or put it in .aoc-session to auto-fetch)"
fi
