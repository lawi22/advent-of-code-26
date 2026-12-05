package aoc;

import java.util.*;

public class Day02 {

    public static void main(String[] args) {
        String input = Utils.input(2, args);
        Utils.time("Part 1", () -> part1(input));
        Utils.time("Part 2", () -> part2(input));
    }

    static Object part1(String input) {
        List<String> lines = Utils.lines(input);

        // instructions / steps to take
        char[] inst = lines.get(0).toCharArray();

        // order pattern
        String order = "roygbv";

        // current tile and step count
        char curr = 'r';
        int steps = 0;

        for (int i = 0; i < inst.length; i++) {

        }

        for (char c : inst) {
            int stepsToTake = 0;
            int i = order.indexOf(c);
            int j = order.indexOf(curr);

            // every time j > i we wrap around
            // handle j - i = 0 in ternary
            if (j > i) {
                stepsToTake = 6 - (j - i);
            } else {
                stepsToTake = i - j == 0 ? 6 : i - j;
            }

            // add steps
            steps = steps + stepsToTake;

            // change current
            curr = c;
        }
        return steps;
    }

    static Object part2(String input) {
        List<String> lines = Utils.lines(input);

        // instructions / steps to take
        char[] inst = lines.get(0).toCharArray();

        // order pattern
        String order = "roygbv";

        // current tile and step count
        char curr = 'r';
        int steps = 0;

        Map<Character, Integer> map = new HashMap<>();

        // count how many of each step we have
        for (char c : inst) {
            map.put(c, map.get(c) == null ? 1 : map.get(c) + 1);
        }

        for (int i = 0; i < inst.length; i++) {
            int highestDistance = 0;
            char best = curr;
            for (Character c : map.keySet()) {
                int charAmount = map.get(c);
                int indexOfMapCharacter = order.indexOf(c);
                int indexOfCurrentCharacter = order.indexOf(curr);

                // revise the operation
                int distance = 0;
                if (indexOfCurrentCharacter > indexOfMapCharacter) {
                    distance = 6 - (indexOfCurrentCharacter - indexOfMapCharacter);
                } else {
                    distance = indexOfMapCharacter - indexOfCurrentCharacter == 0
                            ? 6
                            : indexOfMapCharacter - indexOfCurrentCharacter;
                }

                if (distance > highestDistance) {
                    highestDistance = distance;
                    best = c;
                }
            }
            curr = best;
            steps = steps + highestDistance;

            // clean map to remove the color we used.
            int charAmount = map.get(best) - 1;
            if (charAmount <= 0) {
                map.remove(best);
            } else {
                map.put(best, charAmount);
            }
        }

        return steps;
    }
}
