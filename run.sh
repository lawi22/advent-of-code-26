#!/usr/bin/env bash
# Usage: ./run.sh <day> [example]
set -euo pipefail
cd "$(dirname "$0")"
day=${1:?usage: ./run.sh <day> [example]}
nn=$(printf "%02d" "$day")
rm -rf out && javac -d out src/aoc/*.java
java -cp out "aoc.Day$nn" "${@:2}"
