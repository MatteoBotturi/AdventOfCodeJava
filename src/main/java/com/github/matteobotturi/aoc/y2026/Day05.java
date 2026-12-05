package com.github.matteobotturi.aoc.y2026;

import com.github.matteobotturi.aoc.common.Day;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class Day05 extends Day {
    public Day05() {
        super(2026, 5);
    }

    private enum Operation {
        APPEND,
        MULTIPLY,
        DIVIDE,
        REPLACE,
        OCT,
        BKSP
    }

    private static Operation giveButton(String command) {
        if (command.contains("*")) {
            return Operation.MULTIPLY;
        }
        else if (command.contains("/")) {
            return Operation.DIVIDE;
        }
        else if (command.contains("->")) {
            return Operation.REPLACE;
        }
        else if (command.contains("oct")) {
            return Operation.OCT;
        }
        else if (command.contains("bksp")) {
            return Operation.BKSP;
        }
        else {
            return Operation.APPEND;
        }
    }

    private static class Button {
        public final Operation operation;
        public long value;
        public long value2;

        public Button(String command) {
            operation = giveButton(command);

            if (operation == Operation.APPEND) {
                value = Long.parseLong(command.substring(1, command.length() - 1));
            }
            else if (operation == Operation.MULTIPLY || operation == Operation.DIVIDE) {
                value = Long.parseLong(command.substring(2, command.length() - 1));
            }
            else if (operation == Operation.REPLACE) {
                String[] args = command.substring(1, command.length() - 1).split("->");
                value = Long.parseLong(args[0]);
                value2 = Long.parseLong(args[1]);
            }
        }

        public long execute(long display, boolean limitFourDigits) {
            long next = switch (operation) {
                case APPEND -> display == 0 ? value : Long.parseLong(display + "" + value);
                case MULTIPLY -> display * value;
                case DIVIDE -> display / value;
                case REPLACE -> Long.parseLong(String.valueOf(display).replace(String.valueOf(value), String.valueOf(value2)));
                case OCT -> Long.parseLong(Long.toOctalString(display));
                case BKSP -> display / 10;
            };

            if (limitFourDigits && next > 9999) {
                return display;
            }

            return next;
        }
    }

    private record State(long value, int steps) {}

    private Button[] parseButtons(List<String> lines) {
        String[] commands = lines.getFirst().trim().split(" ");
        Button[] buttons = new Button[commands.length];

        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new Button(commands[i]);
        }

        return buttons;
    }

    @Override
    public Object part1(List<String> lines) {
        Button[] buttons = parseButtons(lines);

        Set<Long> reachable = new HashSet<>();
        Set<State> visitedStates = new HashSet<>();
        Queue<State> queue = new ArrayDeque<>();

        State start = new State(0L, 0);
        reachable.add(0L);
        visitedStates.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            State current = queue.poll();

            if (current.steps() == 3) {
                continue;
            }

            for (Button btn : buttons) {
                long nextVal = btn.execute(current.value(), false);
                State nextState = new State(nextVal, current.steps() + 1);

                reachable.add(nextVal);
                if (visitedStates.add(nextState)) {
                    queue.add(nextState);
                }
            }
        }

        long sum = 0;
        for (long val : reachable) {
            sum += val;
        }

        return sum;
    }

    @Override
    public Object part2(List<String> lines) {
        Button[] buttons = parseButtons(lines);

        Set<Long> visited = new HashSet<>();
        Queue<Long> queue = new ArrayDeque<>();

        visited.add(0L);
        queue.add(0L);

        while (!queue.isEmpty()) {
            long current = queue.poll();

            for (Button btn : buttons) {
                long next = btn.execute(current, true);
                if (visited.add(next)) {
                    queue.add(next);
                }
            }
        }

        long sum = 0;
        for (long val : visited) {
            sum += val;
        }

        return sum;
    }

    @Override
    public String[] parts_1_and_2(List<String> lines) {
        return new String[0];
    }
}