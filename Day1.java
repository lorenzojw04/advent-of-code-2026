import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day1_old {
    
    public static void main(String [] args) {
        
    System.out.println("Part 1: " + part1(getInput()));
    System.out.println("Part 2: " + part2(getInput()));
           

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

    /* Things to do:
        Create hash 
        loop through the file
        in the loop i need to first check if current id is there
        if yes, add 1 to 2nd field 
        if no add to 1st field and one second
    
    */ 
   
    
    public static Map<String, Integer> getFrequencies (List<String> input) {
        Map<String, Integer> freq = new HashMap<>();
        for (int i = 0; i < input.size(); i ++) {

            if (freq.containsKey(input.get(i))){

                freq.put(input.get(i), freq.get(input.get(i)) + 1);
            }

            else {

                freq.put(input.get(i), 1);
            }
        }

   
        return freq;
    }
    

    public static int part1(List<String> input) {

        Map<String, Integer> freq = getFrequencies(input);
    
        int result = 1;
        for (int i = 0; i < 3; i++) {
            
            
            String currentKey = "";
            int highestValue = 0;

            for (String key : freq.keySet()) {
                
                if (freq.get(key) > highestValue) {
                    highestValue = freq.get(key);
                    currentKey = key;
                }
            

            }  
        
            result *= Integer.parseInt(currentKey);
            freq.remove(currentKey);
    
        }

        return result;
    }

    public static int part2(List<String> input) {

        Map<String, Integer> freq = getFrequencies(input);

        int result = 1;
        for (int i = 0; i < 3; i++) {

            String currentKey = "";
            int lowestValue = Integer.MAX_VALUE;

            for (String key : freq.keySet()) {

                if (freq.get(key) < lowestValue) {
                    lowestValue = freq.get(key);
                    currentKey = key;
                }

            }

            result *= Integer.parseInt(currentKey);
            freq.remove(currentKey);
        }

        return result;

    }

}

