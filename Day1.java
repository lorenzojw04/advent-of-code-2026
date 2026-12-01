import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day1 {
    
    public static void main(String [] args) {
        
        

    }

    public static List<String> getInput() {
        List<String> res = new ArrayList<>();
        try {
            res = Files.readAllLines(Path.of("./Inputs/input1.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }




}

