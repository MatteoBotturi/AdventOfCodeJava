# Advent of Code (Java)

My personal solutions for [Advent of Code](https://adventofcode.com/) written in Java, structured as a clean, multi-year Maven project.

## Project Structure
```text
AdventOfCodeJava
├── pom.xml
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── com/github/matteobotturi/aoc
        │       ├── Main.java                 # Central entry point / runner
        │       ├── common/
        │       │   ├── Day.java              # Base abstract class with execution timing
        │       │   └── InputReader.java      # Classpath resource loader
        │       └── y2026/                    # My implementations for year 2026
        │           ├── Day00.java            # Template for a new day
        │           ├── Day01.java
        │           └── ...
        └── resources/
            └── y2026/
                ├── day00_example.txt         # Placeholder for the example input from puzzle description
                ├── day00.txt                 # Placeholder for the personal input
                ├── day01_example.txt         # Example input from puzzle description
                ├── day01.txt                 # Personal puzzle input (git-ignored)
                └── ...
```
## Input Files & Copyright Policy
The official [Advent of Code FAQ](https://adventofcode.com/2026/about#faq_copying) say:
> [!IMPORTANT]
> _Can I copy/redistribute part of Advent of Code?_ Please don't. Advent of Code is free to _use_, not free to copy. If you're posting a code repository somewhere, please don't include parts of Advent of Code like **the puzzle text** or **your inputs**. If you're making a website, please don't make it look like Advent of Code or name it something similar.

The puzzle text and the personal inputs (`dayXX.txt`) are **excluded** from version control via `.gitignore`.

- `dayXX_example.txt`: Example inputs provided in the public puzzle descriptions (tracked in Git).
- `day00.txt`: A template file included in the year's resource folder to demonstrate where and how input files should be placed.
- `dayXX.txt`: Your personal puzzle input downloaded from the Advent of Code website. To run a solution on real data, create `src/main/resources/y<YEAR>/day<XX>.txt` and paste your input there.

## How to Run

### Prerequisites
- Java 25
- Maven 3.8+

### Running from an IDE (IntelliJ IDEA)
1. Clone the repository and open it as a Maven project.
2. Add your personal input file in `src/main/resources/y<YEAR>/day<XX>.txt`.
3. Open `Main.java`, instantiate the desired day, and run `main()`:
   1. You can run both part 1 and part 2 together with a `true` as second parameter:
    ```java
    public static void main(String[] args) {
        new Day01().run(true, true);  // Run against day01_example.txt; together part 1 and 2
        new Day01().run(false, true); // Run against day01.txt; together part 1 and 2
    }
    ```
   2. Or You can run the two parts separated with a `false` as second parameter:
    ```java
    public static void main(String[] args) {
        new Day01().run(true, false);  // Run against day01_example.txt; part 1 and 2 separated
        new Day01().run(false, false); // Run against day01.txt; part 1 and 2 separated
    }
    ```

### Running via Maven CLI
```bash
mvn compile exec:java
```

## Adding a New Day
1. Create `DayXX.java` inside `src/main/java/com/github/matteobotturi/aoc/y<YEAR>/` extending `Day` (from `src/main/java/com/github/matteobotturi/aoc/common/Day.java`) (you can copy `Day00.java` as a starting point).
2. Pass the year and day number to `super(year, day)` in the constructor.
3. Implement `part1(List<String> lines)` and `part2(List<String> lines)` where `List<String> lines` are the `String` lines from the input file.
4. Add `dayXX_example.txt` and `dayXX.txt` under `src/main/resources/y<YEAR>/`.