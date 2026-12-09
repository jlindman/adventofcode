package y2026;

import java.awt.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Day5 {
    static String puzzleInput = """
            [/2] [*8] [3] [oct] [1->9] [4] [bksp] [0->9] [*6]
            """;

    public static void main(String[] args) {
        Day5 event = new Day5();
        event.solvePart1();
//        event.solvePart2();
    }

    static String testInput = """
            1: [9][oct][bksp]
            2: [9][/2][/2]
            4: [9][/2]
            5: [9][oct][/2]
            8: [9][*9][bksp]
            9: [9]
            11: [9][oct]
            13: [9][oct][oct]
            36: [9][/2][*9]
            40: [9][*9][/2]
            49: [9][9][/2]
            81: [9][*9]
            89: [9][*9][1->9]
            99: [9][9]
            119: [9][oct][9]
            121: [9][*9][oct]
            143: [9][9][oct]
            729: [9][*9][*9]
            819: [9][*9][9]
            891: [9][9][*9]
            999: [9][9][9]
            """;

    String buttonInput = "[-] [9] [*9] [/2] [1->9] [oct] [bksp]";

    private void solvePart1() {
        testInput.lines().forEach(
                line -> {
                    String expected = line.substring(0, line.indexOf(':'));
                    String[] split = line.substring(line.indexOf('[') + 1, line.length() - 1).split("]\\[");
//                    System.out.println("value = " + expected + ", split = " + Arrays.asList(split));

                    Micro micro = new Micro();
                    for (String b : split) {
                        micro.pressButton(b);
                    }
//                    System.out.println(line + " - result = " + micro.getValue() + ", expected = " + expected);
                    assert micro.getValue().equals(expected);
                });

//        String[] buttons = buttonInput.substring(buttonInput.indexOf('[') + 1, buttonInput.length() - 1).split("] ?\\[");
        String input = "[-] " + puzzleInput;
        System.out.println(input.trim().substring(input.indexOf('[') + 1, input.length() - 2));
        String[] buttons = input.substring(input.indexOf('[') + 1, input.length() - 2).split("] ?\\[");

        Set<Integer> numbers = new HashSet<>();

        for (String b3 : buttons) {
            for (String b2 : buttons) {
               for (String b1 : buttons) {
                   if (b1.equals("-")) {
                       continue;
                   }
                   if (b2.equals("-") && !b3.equals("-")) {
                       continue;
                   }
                   Micro micro = new Micro().pressButton(b1).pressButton(b2).pressButton(b3);
                   System.out.printf("%s: [%s][%s][%s]%n", micro.getValue(), b1, b2, b3);
                   numbers.add(Integer.parseInt(micro.getValue()));
               }
            }
        }
        int total = numbers.stream().reduce(Integer::sum).orElse(0);
        System.out.printf("%nTotal: %d", total);
    }

    static class Micro {
        private String value = "0";

        public String getValue() {
            return value;
        }

        public Micro pressButton(String b) {
            if (b.matches("\\d")) {
                value = value.equals("0") ? b : value + b;
            } else if (b.charAt(0) == '*') {
                value = "" + Integer.parseInt(value) * Integer.parseInt(b.substring(1));
            } else if (b.charAt(0) == '/') {
                value = "" + Integer.parseInt(value) / Integer.parseInt(b.substring(1));
            } else if (b.matches("\\d->\\d")) {
                String org = b.substring(0, b.indexOf('-'));
                String newValue = b.substring(b.indexOf('>') + 1);
                value = value.equals("0") ? newValue : value.replaceAll(org, newValue);
            } else if (b.equals("oct")) {
                value = Integer.toOctalString(Integer.parseInt(value));
                value = "" + Integer.parseInt("0" + value);
            } else if (b.equals("bksp")) {
                value = value.length() == 1 ? "0" : value.substring(0, value.length() - 1);
            } else if (b.equals("-")) {
                return this;
            } else {
                throw new IllegalArgumentException("Illegal button " + b);
            }
            return this;
        }
    }

    private void solvePart2()
    {
        String input = "[-] " + puzzleInput;
        System.out.println(input.trim().substring(input.indexOf('[') + 1, input.length() - 2));
        String[] buttons = input.substring(input.indexOf('[') + 1, input.length() - 2).split("] ?\\[");

        Set<Integer> numbers = new HashSet<>();

        for (String b3 : buttons) {
            for (String b2 : buttons) {
                for (String b1 : buttons) {
                    if (b1.equals("-")) {
                        continue;
                    }
                    if (b2.equals("-") && !b3.equals("-")) {
                        continue;
                    }
                    Micro micro = new Micro().pressButton(b1).pressButton(b2).pressButton(b3);
                    System.out.printf("%s: [%s][%s][%s]%n", micro.getValue(), b1, b2, b3);
                    numbers.add(Integer.parseInt(micro.getValue()));
                }
            }
        }
        int total = numbers.stream().reduce(Integer::sum).orElse(0);
        System.out.printf("%nTotal: %d", total);
    };
}