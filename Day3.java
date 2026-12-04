import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Day3 {



    public static void main (String[] args) {

        System.out.println(part1(getInput()));
        

    }


    

    public static List<String> getInput() {
        List<String> res = new ArrayList<>();
        try {
            res = Files.readAllLines(Path.of("./Inputs/input3.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }


    //make a boolean array, yes if tree no if nothing

    //i need to make 2 loops
    //one loop that checks for trees
    //once i get to a tree, i do another loop. i check using a 2d grid 2x2, 3x3, 4x4 all the way up to max x max (so it doesn't go out of bounds)
    //
    //



    public static boolean[][] booleanGridCreator (List<String> input) {
        boolean[][] booleanGrid = new boolean[input.size()][input.size()];

        for (int y = 0; y < input.size(); y++) {
            for (int x = 0; x < input.size(); x++) {
                if (input.get(y).charAt(x) == '#') {
                    booleanGrid[y][x] = true;
                } else {
                    booleanGrid[y][x] = false;
                }

            }
        }
        return booleanGrid;
    }




}
