package com.github.matteobotturi.aoc.common;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class InputReader {
    public static List<String> readLines(int year, int day, boolean example) {
        String suffix = example ? "_example" : "";
        String fileName = String.format("/y%d/day%02d%s.txt", year, day, suffix);
        try {
            var url = Objects.requireNonNull(
                    InputReader.class.getResource(fileName),
                    "File not found: " + fileName
            );
            return Files.readAllLines(Path.of(url.toURI()));
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException("Error reading the file", e);
        }
    }

    public static char[][] fromListStringToCharMatrix(List<String> lines) {
        char[][] map = new char[lines.size()][lines.getFirst().length()];

        for (int i = 0; i < lines.size(); i++) {
            for (int j = 0; j < lines.get(i).length(); j++) {
                map[i][j] = lines.get(i).charAt(j);
            }
        }

        return map;
    }
}