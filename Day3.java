import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day3 {



    public static void main (String[] args) {

        System.out.println(part1(getInput()));
        

    }


    public static int part1(List<String> input) {
        boolean[][] grid = booleanGridCreator(input);
        int numOfSquares = numberOfSquares(grid);
        return numOfSquares;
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

    //make a big outer loop that stays at one hash until it checks every single other hash adjacent to it
    //i am now going to create a method that finds a hash (true) in a boolean[][] and then the next adjacent one (same y level)
    //then it will go back to the y x index of the first value and go down to y level that is the difference of the first 2 x levels
    //if the distances are equal between the next 2 found ones then square found
    //if not then square not found
    //go to the next hash and repeat
    
    public static int numberOfSquares (boolean[][] booleanGrid) {
        int result = 0;

        for (int y = 0; y < booleanGrid.length; y++) {
            for (int x = 0; x < booleanGrid.length; x++) {
                
                //if found a hash, locate next one and the distance between them
                if (booleanGrid[y][x]) {

                    for (int x2 = x + 1; x2 < booleanGrid[0].length; x2++) {
                        if (booleanGrid[y][x2]) {
                            
                            int side = x2 - x;
                            int bottomYValue = y + side;

                            if (bottomYValue < booleanGrid.length && booleanGrid[bottomYValue][x] && booleanGrid[bottomYValue][x2]) {
                                result++;
                            }
                        }
                    }
                }
            }
        }       
        return result;
    }
}