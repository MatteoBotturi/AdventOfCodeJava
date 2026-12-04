package com.github.matteobotturi.aoc.y2026;

import com.github.matteobotturi.aoc.common.Day;

import java.util.List;

public class Day04 extends Day {
    public Day04() {
        super(2026, 4);
    }

    private long exec(String barcode) {
        for (int i = 1; i <= barcode.length(); i++) {
            String[] substrings = divideString(barcode, i);

            if (check(i, substrings)) {
                return i;
            }
        }

        throw new IllegalStateException("Barcode: '" + barcode);
    }

    private String[] divideString(String barcode, int modelLength) {

        int times;

        for (times = 0; true; times++) {
            if (modelLength * times >= barcode.length()) {
                break;
            }
        }

        barcode += ("?".repeat(modelLength * times - barcode.length()));

        String[] substrings = new String[times];

        for (int i = 0; i < times; i++) {
            substrings[i] = barcode.substring(i * modelLength, i * modelLength + modelLength);
        }

        return substrings;
    }

    private boolean check(int modelLength, String[] substrings) {
        for (int j = 0; j < modelLength; j++) {

            char model = substrings[0].charAt(j);

            for (int k = 1; k < substrings.length; k++) {

                char toCheck = substrings[k].charAt(j);

                if (model == '?') {
                    model = toCheck;
                }
                else if (toCheck == '?') {
                    continue;
                }
                else if (model != toCheck) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public Object part1(List<String> lines) {
        long result = 0;

        for (String barcode : lines) {
            result += exec(barcode);
        }

        return result;
    }

    @Override
    public Object part2(List<String> lines) {
        String barcode = "";

        for (String subBarcode : lines) {
            barcode += subBarcode;
        }

        return exec(barcode);
    }

    @Override
    public String[] parts_1_and_2(List<String> lines) {
        return new String[0];
    }
}
