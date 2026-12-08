import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day5 {

    public static void main(String[] args) {

        System.out.println(parseInput(getInput()));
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


    public static void presses(String[] input) {

        int currentScreen = 0;
        for (int i = 0; i < input.length; i++) {
            boolean isNum = false;
            if (input[i] != null && !input[i].isEmpty()) {
                try {
                    Integer.parseInt(input[i]);
                    isNum = true;
                } catch (NumberFormatException e) {
                    isNum = false;
                }
            }

            // base 10 to base 8 converter
            if (input[i].equals("oct")) {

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
            } else if (input[i].equals("bksp")) {

                if (currentScreen < 10) {
                    currentScreen = 0;
                } else {
                    currentScreen /= 10;
                }


            } else if (input[i].contains("->")) {

            //multiply currentScreen by the inputted value
            } else if (input[i].startsWith("*")) {
                int multiplier = Integer.parseInt(input[i].substring(1));
                currentScreen *= multiplier;
            
            //divide currentScreen by the inputted value
            } else if (input[i].startsWith("/")) {
                int divisor = Integer.parseInt(input[i].substring(1));
                currentScreen /= divisor;
            
            //append value to the end
            } else if (isNum) {
                currentScreen = currentScreen * 10 + Integer.parseInt(input[i]);
            }
        }

    }

}