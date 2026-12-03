import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day2 {

    public static void main(String[] args) {
        System.out.println(programLoop1(getInput()));
        //System.out.println(rearrangedList(getInput()));
        System.out.println(programLoop2(getInput()));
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

    public static int programLoop1(String input) {
        char[] roygbv = "roygbv".toCharArray();
        int result = 0;
        int currentValue = 0;

        for (int i = 0; i < input.length();) {
            currentValue = (currentValue + 1) % 6;
            result++;

            if (input.charAt(i) == roygbv[currentValue]) {
                i++;
            }
        }

        return result;
    }

    public static int programLoop2(String input) {
        String roygbv = "roygbv";
        int result = 0;
        char currentValue = 'r';
        int[] colour = new int[6]; 

        for (int i = 0; i < input.length(); i++) {

            char c = input.charAt(i);
            int index = roygbv.indexOf(c);
            colour[index]++;
        }

        for (int j = 0; j < input.length(); j++) {

            int index_ = roygbv.indexOf(currentValue);

            if (colour[index_] > 0) {
                result += 6;
                colour[index_]--;

            } else {
                for (int distance = 5; distance >= 1; distance--) {
                    int nextIndex = (index_ + distance) % 6;
                    if (colour[nextIndex] > 0) {
                        result += distance;
                        currentValue = roygbv.charAt(nextIndex);
                        break;
                    }
                }

            }

        }



        return result;
    }

























    /*public static int rearrangedList(String res) {
        String rs = " ";
        String os = " ";
        String ys = " ";
        String gs = " ";
        String bs = " ";
        String vs = " ";

        char[] fromInput = res.toCharArray();

        for (int i = 0; i < res.length(); i++) {
            char currentValue = fromInput[i];

            if (currentValue == 'r') {
                rs += currentValue;
            } else if (currentValue == 'o') {
                os += currentValue;
            } else if (currentValue == 'y') {
                ys += currentValue;
            } else if (currentValue == 'g') {
                gs += currentValue;
            } else if (currentValue == 'b') {
                bs += currentValue;
            } else if (currentValue == 'v') {
                vs += currentValue;
            }
        }

        int rsDistance = 0;
        int osDistance = 0;
        int ysDistance = 0;
        int gsDistance = 0;
        int bsDistance = 0;
        int vsDistance = 0;

        for (int j = 0; j < rs.length(); j++) {
            rsDistance += rs.length() - j;
        }
        for (int k = 0; k < os.length(); k++) {
            osDistance += os.length() - k;
        }
        for (int l = 0; l < ys.length(); l++) {
            ysDistance += ys.length() - l;
        }
        for (int m = 0; m < gs.length(); m++) {
            gsDistance += gs.length() - m;
        }
        for (int n = 0; n < bs.length(); n++) {
            bsDistance += bs.length() - n;
        }
        for (int o = 0; o < vs.length(); o++) {
            vsDistance += vs.length() - o;
        }

        int totalDistance = rsDistance + osDistance + ysDistance + gsDistance + bsDistance + vsDistance;

        return totalDistance;
    }

    */













}