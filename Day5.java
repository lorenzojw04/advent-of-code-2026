import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day5 {

    public static void main (String[] args) {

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
        
            slices[i] = slices[i].replace("[","").replace("]","");
        }  
        return slices;
        

    }


}


