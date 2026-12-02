package com.github.matteobotturi.aoc.y2026;

import com.github.matteobotturi.aoc.common.Day;

import java.util.HashMap;
import java.util.List;

public class Day02 extends Day {
    public Day02() {
        super(2026, 2);
    }

    @Override
    public Object part1(List<String> lines) {
        char current = 'r';

        long res = 0;

        for (char c : lines.getFirst().toCharArray()) {
            String waypoints = "roygbv";
            waypoints += waypoints;
            waypoints = waypoints.substring(waypoints.indexOf(current) + 1);

            res += waypoints.indexOf(c) + 1;

            current = c;
        }

        return res;
    }

    @Override
    public Object part2(List<String> lines) {
        char current = 'r';

        long res = 0;

        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : lines.getFirst().toCharArray()) {
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            }
            else {
                map.put(c, 1);
            }
        }

        for (int i = 0; i < lines.getFirst().length(); i++) {
            String waypoints = "roygbv";
            waypoints += waypoints;

            a: for (int j = 6; j > 0; j--) {
                char toCheckIfPresent = waypoints.charAt(waypoints.indexOf(current) + 6 - j);

                if (map.containsKey(toCheckIfPresent)) {
                    current = toCheckIfPresent;

                    map.put(toCheckIfPresent, map.get(toCheckIfPresent) - 1);

                    if (map.get(toCheckIfPresent) == 0) {
                        map.remove(toCheckIfPresent);
                    }

                    res += j;

                    break a;
                }
            }
        }

        return res;
    }

    @Override
    public String[] parts_1_and_2(List<String> lines) {
        return new String[0];
    }
}
