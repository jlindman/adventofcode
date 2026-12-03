package y2026;

import java.util.Map;

import static java.nio.file.Files.move;

public class Day2
{
    static final String testInput = "obbvb";

    static String input = """
""";

    public static void main(String[] args)
    {
        Day2 event = new Day2();
        event.solvePart1();
        //event.solvePart2();
    }

    move(char next)
    {
        Map<String, Integer> dist =
                Map.of(
                        "ro", 1,
                        "ry", 2,
                        "rg", 3,
                        "rb", 4,
                        "rv", 5,
                        "rr", 6,

                        "oy", 1,
                        "og", 2,
                        "ob", 3,
                        "ov", 4,
                        "or", 5,
                        "oo", 6,

                        );

        totalDistance +=
        switch (current) {
            case 'r' -> {
                int i = switch (next) {
                    case 'o' -> 1;
                    case 'y' -> 2;
                    case 'b' -> 3;
                    case 'v' -> 4;
                    case 'r' -> 5;
                    default -> throw new IllegalStateException("Unexpected value: " + next);
                };
                yield i;
            }

        }
    }

    int totalDistance = 0;
    int current = 'r'; // start position

    private void solvePart1()
    {
        roygbvr;

        char next = 'o';

        move(next);


        input.lines().map(String::trim).map(Integer::valueOf).sorted();

        System.out.println("Answer: " + answer);
    }

    private void solvePart2()
    {
    };
}
