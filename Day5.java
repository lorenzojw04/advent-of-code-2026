import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Day5 {

    public static void main(String[] args) {

        System.out.println(part1(parseInput(getInput())));
    }

    public static String getInput() {
        String res = "";
        try {
            res = Files.readString(Path.of("./Inputs/input5.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }

    public static String[] parseInput(String input) {

        String[] slices = input.trim().split("\\s+");

        for (int i = 0; i < slices.length; i++) {

            slices[i] = slices[i].replace("[", "").replace("]", "");
        }
        return slices;

    }

    public static int presses(int currentScreen, String button) {
        if (button == null || button.isEmpty()) {
            return currentScreen;
        }

        boolean isNum = false;
        try {
            Integer.parseInt(button);
            isNum = true;
        } catch (NumberFormatException e) {
            isNum = false;
        }

        //base 10 to base 8 converter
        if (button.equals("oct")) {
            if (currentScreen == 0) {
                currentScreen = 0;
            } else {
                int temp = currentScreen;
                int result = 0;
                int place = 1;

                while (temp > 0) {
                    int remainder = temp % 8;
                    result += remainder * place;
                    place *= 10;
                    temp /= 8;
                }

                currentScreen = result;
            }

        //gets rid of the last value
        } else if (button.equals("bksp")) {
            if (currentScreen < 10) {
                currentScreen = 0;
            } else {
                currentScreen /= 10;
            }

        //replace all As (if found) with B
        } else if (button.contains("->")) {
            int firstValue = Integer.parseInt(button.split("->")[0]);
            int secondValue = Integer.parseInt(button.split("->")[1]);

            String screenText = String.valueOf(currentScreen);
            StringBuilder updated = new StringBuilder();

            for (int j = 0; j < screenText.length(); j++) {
                char ch = screenText.charAt(j);
                int digit = ch - '0';

                if (digit == firstValue) {
                    updated.append(secondValue);
                } else {
                    updated.append(ch);
                }
            }

            if (updated.length() == 0) {
                currentScreen = 0;
            } else {
                currentScreen = Integer.parseInt(updated.toString());
            }

        //multiply currentScreen by the inputted value
        } else if (button.startsWith("*")) {
            int multiplier = Integer.parseInt(button.substring(1));
            currentScreen *= multiplier;

        //divide currentScreen by the inputted value
        } else if (button.startsWith("/")) {
            int divisor = Integer.parseInt(button.substring(1));
            currentScreen /= divisor;

        //append value to the end
        } else if (isNum) {
            currentScreen = currentScreen * 10 + Integer.parseInt(button);
        }

        return currentScreen;
    }

    //we need to implement a bfs as its trying to find the best after 3 presses (3 levels down)
    public static int part1(String[] input) {
        int result = 0;

        Set<Integer> seen = new HashSet<>();
        Set<Integer> currentLevel = new HashSet<>();
        currentLevel.add(0);

        for (int depth = 0; depth < 3; depth++) {
            Set<Integer> nextLevel = new HashSet<>();
            for (int screen : currentLevel) {
                for (String button : input) {
                    int next = presses(screen, button);
                    seen.add(next);
                    nextLevel.add(next);
                }
            }
            currentLevel = nextLevel;
        }


        for (int value : seen) {
            result += value;
        }
        return result;
    }

}