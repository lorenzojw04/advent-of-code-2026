import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day2 {
    
    public static void main(String [] args) {
        
        System.out.println(programLoop(getInput()));
    
           

    }

    public static String getInput() {
        String res = "";
        try {
            res = Files.readString(Path.of("./Inputs/input2.txt")).trim();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }


    public static int programLoop(String res) {
        char [] roygbv = "roygbv".toCharArray();
        int result = 0;
        int currentValue = 0;
        

        for (int i = 0; i < res.length();) {
            if (res.charAt(i) != roygbv[currentValue]) {
                currentValue = (currentValue + 1) % 6;
                result ++;
            } 
            if (res.charAt(i) == roygbv[currentValue]) {
                i++;
            }
            

        }



        return result;

    }

}