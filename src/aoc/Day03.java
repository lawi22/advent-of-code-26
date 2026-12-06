package aoc;

import java.util.*;

public class Day03 {

    public static void main(String[] args) {
        String input = Utils.input(3, args);
        Utils.time("Part 1", () -> part1(input));
        Utils.time("Part 2", () -> part2(input));
    }

    static Object part1(String input) {
        List<String> lines = Utils.lines(input);
        char[][] grid = Utils.grid(input);
        int squares = 0;

        for (int i = 0; i < grid.length; i++) {
            List<Integer> trees = new ArrayList<>();

            for (int j = 0; j < grid[i].length; j++) {
                //System.out.println(grid[i][j]);

                if (grid[i][j] == '#') {
                    trees.add(j);
                }
            }

            // only iterate if more than 1 tree
            // otherwise no square is possible.
            if (trees.size() > 1) {
                for (int j = trees.size() - 1; j >= 1; j--) {

                    for (int k = j - 1; k >= 0; k--) {
                        int rowOfInterest = i + (trees.get(j) - trees.get(k));

                        if (rowOfInterest < grid.length) {
                            if (grid[rowOfInterest][trees.get(k)] == '#' && grid[rowOfInterest][trees.get(j)] == '#') {
                                squares++;
                            }
                        }
                    }
                }
            }
        }
        return squares;
    }

    static Object part2(String input) {
        List<String> lines = Utils.lines(input);
        return 0;
    }
}
