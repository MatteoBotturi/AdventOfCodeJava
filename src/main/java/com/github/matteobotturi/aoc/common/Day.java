package com.github.matteobotturi.aoc.common;

import java.util.List;

public abstract class Day {
    private final int year;
    private final int day;

    public Day(int year, int day) {
        this.year = year;
        this.day = day;
    }

    public abstract Object part1(List<String> lines);
    public abstract Object part2(List<String> lines);

    public abstract String[] parts_1_and_2(List<String> lines);

    public void run(RunType runType, boolean together) {
        if (runType == RunType.EXAMPLE) {
            run(true, together);
        }
        else if (runType == RunType.REAL) {
            run(false, together);
        }
        else if (runType == RunType.BOTH) {
            run(true, together);
            run(false, together);
        }
    }

    public void run(boolean useExample, boolean together) {
        List<String> lines = InputReader.readLines(year, day, useExample);

        if (!together) {
            long start1 = System.nanoTime();
            Object res1 = part1(lines);
            double time1 = (System.nanoTime() - start1) / 1_000_000.0;

            long start2 = System.nanoTime();
            Object res2 = part2(lines);
            double time2 = (System.nanoTime() - start2) / 1_000_000.0;

            System.out.printf("=== %d Day %02d (%s) ===%n", year, day, useExample ? "EXAMPLE" : "REAL");
            System.out.printf("Part 1: %-20s (%.3f ms)%n", res1, time1);
            System.out.printf("Part 2: %-20s (%.3f ms)%n", res2, time2);
        }
        else {
            long start = System.nanoTime();
            String[] res = parts_1_and_2(lines);
            double time = (System.nanoTime() - start) / 1_000_000.0;

            System.out.printf("=== %d Day %02d (%s) ===%n", year, day, useExample ? "EXAMPLE" : "REAL");
            System.out.printf("Part 1: %-20s%n", res[0]);
            System.out.printf("Part 2: %-20s%n", res[1]);
            System.out.printf("Time: %.3f ms", time);
        }
    }
}
