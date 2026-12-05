package aoc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Utils {
    private Utils() {}

    /** Reads inputs/dayNN.txt, or inputs/dayNN-example.txt when the first CLI arg is "example". */
    public static String input(int day, String[] args) {
        String suffix = args.length > 0 && args[0].equals("example") ? "-example" : "";
        Path path = Path.of("inputs", String.format("day%02d%s.txt", day, suffix));
        try {
            return Files.readString(path).stripTrailing();
        } catch (IOException e) {
            throw new RuntimeException("Could not read " + path + " (did you fetch the input?)", e);
        }
    }

    public static List<String> lines(String input) {
        return new ArrayList<>(input.lines().toList());
    }

    public static char[][] grid(String input) {
        return input.lines().map(String::toCharArray).toArray(char[][]::new);
    }

    public static long[] longs(String s) {
        return Arrays.stream(s.trim().split("[^-\\d]+")).filter(t -> !t.isEmpty()).mapToLong(Long::parseLong).toArray();
    }

    public static int[] ints(String s) {
        return Arrays.stream(longs(s)).mapToInt(l -> (int) l).toArray();
    }

    public static void time(String label, java.util.function.Supplier<Object> part) {
        long start = System.nanoTime();
        Object result = part.get();
        double ms = (System.nanoTime() - start) / 1e6;
        System.out.printf("%s: %s  (%.1f ms)%n", label, result, ms);
    }
}
