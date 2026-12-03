package com.github.matteobotturi.aoc.y2026;

import com.github.matteobotturi.aoc.common.Day;
import com.github.matteobotturi.aoc.common.InputReader;

import java.util.List;

public class Day03 extends Day {
    public Day03() {
        super(2026, 3);
    }

    @Override
    public Object part1(List<String> lines) {
        char[][] map = InputReader.fromListStringToCharMatrix(lines);

        long count = 0;

        for (int i = 0; i < map.length - 1; i++) {
            for (int j = 0; j < map[0].length - 1; j++) {

                if (map[i][j] != '#') {
                    continue;
                }


                for (int k = 1; true; k++) {
                    try {
                        if (map[i + k][j + k] != '#' || map[i][j + k] != '#' || map[i + k][j] != '#') {
                            continue;
                        }

                        count++;
                    }
                    catch (IndexOutOfBoundsException e) {
                        break;
                    }
                }

            }
        }

        return count;
    }

    @Override
    public Object part2(List<String> lines) {
        char[][] map = InputReader.fromListStringToCharMatrix(lines);

        /*        ┌──────────
        .     i,j │  .     .
                  │
         .     .  │  .     ▣
                  │
         □     .  │  .     .
                  │
         .     .  │  □     .

         */

        long count = 0;

        for (int i = 0; i < map.length - 1; i++) {
            for (int j = 0; j < map[0].length - 1; j++) {

                if (map[i][j] != '#') {
                    continue;
                }

                for (int k = i; k < map.length; k++) {
                    for (int l = j + 1; l < map[0].length; l++) {
                        try {
                            if (map[k][l] != '#') {
                                continue;
                            }

                            int diffIK = k - i;
                            int diffJL = l - j;

                            if (map[k + diffJL][l - diffIK] != '#' || map[i + diffJL][j - diffIK] != '#') {
                                continue;
                            }

                            count++;
                        }
                        catch (IndexOutOfBoundsException _) {
                        }
                    }
                }
            }
        }

        return count;
    }

    @Override
    public String[] parts_1_and_2(List<String> lines) {
        return new String[0];
    }
}
