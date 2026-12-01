package com.github.matteobotturi.aoc.y2026;

import com.github.matteobotturi.aoc.common.Day;

import java.util.HashMap;
import java.util.List;

public class Day01 extends Day {
    public Day01() {
        super(2026, 1);
    }

    private HashMap<String, Integer> common(List<String> lines) {
        HashMap<String, Integer> label_times = new HashMap<>();

        for (String line : lines) {
            if (!label_times.containsKey(line)) {
                label_times.put(line, 0);
            }

            label_times.put(line, label_times.get(line) + 1);
        }

        return label_times;
    }

    @Override
    public Object part1(List<String> lines) {
        HashMap<String, Integer> label_times = common(lines);

        HashMap<String, Integer> highestTimes = new HashMap<>();

        for (String label : label_times.keySet()) {
            if (highestTimes.size() < 3) {
                highestTimes.put(label, label_times.get(label));
            }
            else {
                String temp = label;

                for (String label_highest : highestTimes.keySet()) {
                    if (highestTimes.get(label_highest) < label_times.get(temp)) {
                        temp = label_highest;
                    }
                }

                if (!temp.equals(label)) {
                    highestTimes.remove(temp);
                    highestTimes.put(label, label_times.get(label));
                }
            }
        }

        long result = 1;

        for (String label : highestTimes.keySet()) {
            int temp = Integer.parseInt(label);
            result *= temp;
        }

        return result;
    }

    @Override
    public Object part2(List<String> lines) {
        HashMap<String, Integer> label_times = common(lines);

        HashMap<String, Integer> lowestTimes = new HashMap<>();

        for (String label : label_times.keySet()) {
            if (lowestTimes.size() < 3) {
                lowestTimes.put(label, label_times.get(label));
            }
            else {
                String temp = label;

                for (String label_highest : lowestTimes.keySet()) {
                    if (lowestTimes.get(label_highest) > label_times.get(temp)) {
                        temp = label_highest;
                    }
                }

                if (!temp.equals(label)) {
                    lowestTimes.remove(temp);
                    lowestTimes.put(label, label_times.get(label));
                }
            }
        }

        long result = 1;

        for (String label : lowestTimes.keySet()) {
            int temp = Integer.parseInt(label);
            result *= temp;
        }

        return result;
    }
}
