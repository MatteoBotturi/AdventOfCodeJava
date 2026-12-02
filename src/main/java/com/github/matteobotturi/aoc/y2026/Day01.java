package com.github.matteobotturi.aoc.y2026;

import com.github.matteobotturi.aoc.common.Day;

import java.util.HashMap;
import java.util.List;

public class Day01 extends Day {
    public Day01() {
        super(2026, 1);
    }

    @Override
    public String[] parts_1_and_2(List<String> lines) {
        HashMap<String, Integer> label_times = new HashMap<>();

        for (String line : lines) {
            if (!label_times.containsKey(line)) {
                label_times.put(line, 0);
            }

            label_times.put(line, label_times.get(line) + 1);
        }

        HashMap<String, Integer> highestTimes = new HashMap<>();
        HashMap<String, Integer> lowestTimes = new HashMap<>();

        for (String label : label_times.keySet()) {
            if (highestTimes.size() < 3) {
                highestTimes.put(label, label_times.get(label));
                lowestTimes.put(label, label_times.get(label));
            }
            else {
                String temp_high = label;

                for (String label_highest : highestTimes.keySet()) {
                    if (highestTimes.get(label_highest) < label_times.get(temp_high)) {
                        temp_high = label_highest;
                    }
                }

                if (!temp_high.equals(label)) {
                    highestTimes.remove(temp_high);
                    highestTimes.put(label, label_times.get(label));
                }

                String temp_low = label;

                for (String label_lowest : lowestTimes.keySet()) {
                    if (lowestTimes.get(label_lowest) > label_times.get(temp_low)) {
                        temp_low = label_lowest;
                    }
                }

                if (!temp_low.equals(label)) {
                    lowestTimes.remove(temp_low);
                    lowestTimes.put(label, label_times.get(label));
                }
            }
        }

        long result_high = 1;
        long result_low = 1;

        for (String label : highestTimes.keySet()) {
            int temp_high = Integer.parseInt(label);
            result_high *= temp_high;
        }

        for (String label : lowestTimes.keySet()) {
            int temp_low = Integer.parseInt(label);
            result_low *= temp_low;
        }

        return new String[]{"" + result_high, "" + result_low};
    }

    @Override
    public Object part1(List<String> lines) {
        return null;
    }

    @Override
    public Object part2(List<String> lines) {
        return null;
    }
}
