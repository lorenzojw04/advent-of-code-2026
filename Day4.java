import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day4 {


    public static void main (String[] args) {

        System.out.println(getInput());
    }
    

    public static List<String> getInput() {
        List<String> res = new ArrayList<>();
        try {
            res = Files.readAllLines(Path.of("./Inputs/input4.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return res;
    }
    


    public static int part1 (List<String> input) {


        int result = 0;

        //loop through each separate string
        for (String sequence : input) {
            
            //base case if all are one value (?,r etc...)
            char[] barcode = sequence.toCharArray();
            for (int i = 0; i < barcode.length; i++) {

                //check if every j value is the same as the current value at i
                for (int j = 0; j < barcode.length; j++) {


                    if (barcode[j] == '?') {
                        //repopulate every item in the barcode to r if question mark
                        for (int k = 0; k < barcode.length; k++) {
                            barcode[k] = 'r';
                        } else if (barcode is all of the others and carry on from here)
                        
                    }
                }
            }




       }
       return result;
    }
}
