package aoc;

import java.util.*;

public class Day01 {

    public static void main(String[] args) {
        String input = Utils.input(1, args);
        Utils.time("Part 1", () -> part1(input));
        Utils.time("Part 2", () -> part2(input));
    }

    static Object part1(String input) {
        List<String> lines = Utils.lines(input);

        // map
        Map<String, Integer> map = new HashMap<String, Integer>();

        // counting part
        for (String s : lines) {
            map.put(s, map.containsKey(s) ? map.get(s) + 1 : 1);
        }

        // three most occuring
        List<String> keys = new ArrayList<>(map.keySet());
        String[] bigThree = {keys.get(0), keys.get(1), keys.get(2)};
        Arrays.sort(bigThree, (a, b) -> map.get(b) - map.get(a));

        for (int i = 3; i < keys.size(); i++) {

            // current number
            String curr = keys.get(i);
            // current amount of occurrances
            int value = map.get(curr);

            int biggest = map.get(bigThree[0]);
            int smallest = map.get(bigThree[2]);

            if (value > map.get(bigThree[0])) {
                bigThree[2] = bigThree[1];
                bigThree[1] = bigThree[0];
                bigThree[0] = curr;
            } else if (value > map.get(bigThree[1])) {
                bigThree[2] = bigThree[1];
                bigThree[1] = curr;
            } else if (value > map.get(bigThree[2])) {
                bigThree[2] = curr;
            }
        }

        long res = 1;
        for (String s : bigThree) {
            int curr = Integer.parseInt(s);
            res = res * curr;
        }
        return res;
    }

    static Object part2(String input) {
        List<String> lines = Utils.lines(input);

        // map
        Map<String, Integer> map = new HashMap<String, Integer>();

        // counting part
        for (String s : lines) {
            map.put(s, map.containsKey(s) ? map.get(s) + 1 : 1);
        }

        // three most occuring
        List<String> keys = new ArrayList<>(map.keySet());
        String[] smallThree = {keys.get(0), keys.get(1), keys.get(2)};
        // sort smallest first
        Arrays.sort(smallThree, (a, b) -> map.get(a) - map.get(b));

        for (int i = 3; i < keys.size(); i++) {

            // current number
            String curr = keys.get(i);
            // current amount of occurrances
            int value = map.get(curr);

            int smallest = map.get(smallThree[0]);
            int biggest = map.get(smallThree[2]);

            if (value < map.get(smallThree[0])) {
                smallThree[2] = smallThree[1];
                smallThree[1] = smallThree[0];
                smallThree[0] = curr;
            } else if (value < map.get(smallThree[1])) {
                smallThree[2] = smallThree[1];
                smallThree[1] = curr;
            } else if (value < map.get(smallThree[2])) {
                smallThree[2] = curr;
            }
        }

        long res = 1;
        for (String s : smallThree) {
            int curr = Integer.parseInt(s);
            res = res * curr;
        }
        return res;
    }
}
