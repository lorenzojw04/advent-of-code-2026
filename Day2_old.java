import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day2_old {

    public static String getInput() {
        String res = "";
        try {
            res = Files.readString(Path.of("./Inputs/input2.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }

    // red (r), orange (o), yellow (y), green (g), blue (b), and violet (v) is the order it has to go to so if it
    // has a different input it first needs to loop through each one

    // so i need to make a game loop and then a loop within it that checks the current value
    // so i need to create a big loop that loops through each one and each time it passes the correct one add the number of times
    // it looped round to a variable

    public static void main(String[] args) {
        System.out.println(gameLoop(getInput()));
    }

    public static int gameLoop(String res) {
        char[] input = res.toCharArray();
        char[] colourLoop = "roygbv".toCharArray();
        String currentValue = "";
        int distance = 0;

        int end = getInput().length();

        for (int i = 0; i < end; i++) {

            char currentColour = colourLoop[i % colourLoop.length];
            // loop through all 6 every time

            if (currentColour == 'r') {
                currentValue = "r";
                if (currentValue.equals(Character.toString(input[i]))) {
                    distance++;
                } else {
                    if (i + 1 < end && currentValue.equals(Character.toString(input[i + 1]))) {
                        distance += 1;
                    }
                    if (i + 2 < end && currentValue.equals(Character.toString(input[i + 2]))) {
                        distance += 2;
                    }
                    if (i + 3 < end && currentValue.equals(Character.toString(input[i + 3]))) {
                        distance += 3;
                    }
                    if (i + 4 < end && currentValue.equals(Character.toString(input[i + 4]))) {
                        distance += 4;
                    }
                    if (i + 5 < end && currentValue.equals(Character.toString(input[i + 5]))) {
                        distance += 5;
                    } else {
                        distance += 5;
                    }
                }
            }
            if (currentColour == 'o') {
                currentValue = "o";

                if (currentValue.equals(Character.toString(input[i]))) {
                    distance++;
                } else {
                    if (i + 1 < end && currentValue.equals(Character.toString(input[i + 1]))) {
                        distance += 1;
                    }
                    if (i + 2 < end && currentValue.equals(Character.toString(input[i + 2]))) {
                        distance += 2;
                    }
                    if (i + 3 < end && currentValue.equals(Character.toString(input[i + 3]))) {
                        distance += 3;
                    }
                    if (i + 4 < end && currentValue.equals(Character.toString(input[i + 4]))) {
                        distance += 4;
                    }
                    if (i + 5 < end && currentValue.equals(Character.toString(input[i + 5]))) {
                        distance += 5;
                    } else {
                        distance += 5;
                    }
                }
            }
            if (currentColour == 'y') {
                currentValue = "y";
                if (currentValue.equals(Character.toString(input[i]))) {
                    distance++;
                } else {
                    if (i + 1 < end && currentValue.equals(Character.toString(input[i + 1]))) {
                        distance += 1;
                    }
                    if (i + 2 < end && currentValue.equals(Character.toString(input[i + 2]))) {
                        distance += 2;
                    }
                    if (i + 3 < end && currentValue.equals(Character.toString(input[i + 3]))) {
                        distance += 3;
                    }
                    if (i + 4 < end && currentValue.equals(Character.toString(input[i + 4]))) {
                        distance += 4;
                    }
                    if (i + 5 < end && currentValue.equals(Character.toString(input[i + 5]))) {
                        distance += 5;
                    } else {
                        distance += 5;
                    }
                }
            }
            if (currentColour == 'g') {
                currentValue = "g";
                if (currentValue.equals(Character.toString(input[i]))) {
                    distance++;
                } else {
                    if (i + 1 < end && currentValue.equals(Character.toString(input[i + 1]))) {
                        distance += 1;
                    }
                    if (i + 2 < end && currentValue.equals(Character.toString(input[i + 2]))) {
                        distance += 2;
                    }
                    if (i + 3 < end && currentValue.equals(Character.toString(input[i + 3]))) {
                        distance += 3;
                    }
                    if (i + 4 < end && currentValue.equals(Character.toString(input[i + 4]))) {
                        distance += 4;
                    }
                    if (i + 5 < end && currentValue.equals(Character.toString(input[i + 5]))) {
                        distance += 5;
                    } else {
                        distance += 5;
                    }
                }
            }
            if (currentColour == 'b') {
                currentValue = "b";
                if (currentValue.equals(Character.toString(input[i]))) {
                    distance++;
                } else {
                    if (i + 1 < end && currentValue.equals(Character.toString(input[i + 1]))) {
                        distance += 1;
                    }
                    if (i + 2 < end && currentValue.equals(Character.toString(input[i + 2]))) {
                        distance += 2;
                    }
                    if (i + 3 < end && currentValue.equals(Character.toString(input[i + 3]))) {
                        distance += 3;
                    }
                    if (i + 4 < end && currentValue.equals(Character.toString(input[i + 4]))) {
                        distance += 4;
                    }
                    if (i + 5 < end && currentValue.equals(Character.toString(input[i + 5]))) {
                        distance += 5;
                    } else {
                        distance += 5;
                    }
                }
            }
            if (currentColour == 'v') {
                currentValue = "v";
                if (currentValue.equals(Character.toString(input[i]))) {
                    distance++;
                } else {
                    if (i + 1 < end && currentValue.equals(Character.toString(input[i + 1]))) {
                        distance += 1;
                    }
                    if (i + 2 < end && currentValue.equals(Character.toString(input[i + 2]))) {
                        distance += 2;
                    }
                    if (i + 3 < end && currentValue.equals(Character.toString(input[i + 3]))) {
                        distance += 3;
                    }
                    if (i + 4 < end && currentValue.equals(Character.toString(input[i + 4]))) {
                        distance += 4;
                    }
                    if (i + 5 < end && currentValue.equals(Character.toString(input[i + 5]))) {
                        distance += 5;
                    } else {
                        distance += 5;
                    }
                }
            }
        }

        int result1;
        return distance;
    }
}