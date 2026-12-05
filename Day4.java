import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day4 {

    public static void main (String[] args) {

        System.out.println(part1(getInput()));
        System.out.println(part2(getInput()));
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

        //loop through each barcode
        for (String sequence : input) {

            char[] barcode = sequence.toCharArray();

            
            for (int len = 1; len <= barcode.length; len++) {
                boolean isValid = true;

                
                for (int position = 0; position < len; position++) {
                    char slotColour = '?';

                    
                    for (int i = position; i < barcode.length; i += len) {
                        char current = barcode[i];

                        if (current == '?') {
                            continue;
                        } else if (slotColour == '?') {
                            slotColour = current;
                        } else if (current != slotColour) {
                            isValid = false;
                            break;
                        }
                    }
                    if (!isValid) {
                        break;
                    }
                }
                if (isValid) {
                    result += len;
                    break;
                }
            }
        }
        return result;
    }


    public static int part2 (List<String> input) {

        String oneBarcode = String.join("", input);
        return part1(List.of(oneBarcode));
    }

}