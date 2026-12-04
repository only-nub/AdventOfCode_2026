import java.io.IOException;
import java.util.*;

public class Day_04 {
    static String[] input;
    static String input2;
    static void main(String[] args) throws IOException {
        Day_04 d = new Day_04();
        input = FileReader.readFileByRows("inputs/day_04.txt");
        System.out.println(d.part_01(input));
        input2 = Arrays.stream(input).reduce("", (o, e) -> o + e);

        System.out.println(d.part_01(new String[]{input2}));
    }
    int part_01(String[] in) {
        int result = 0;
        for(String row : in){
            boolean periodIsValid = true;
            for(int testPeriod = 1; testPeriod <= row.length(); testPeriod++){
                Map<Integer, Character> modOffsetOfCharacters = new HashMap<>();
                for(int positionInString = 0; positionInString < row.length(); positionInString++){
                    Character c = modOffsetOfCharacters.get(positionInString % testPeriod);
                    if(c == null || c == '?') {
                        modOffsetOfCharacters.put(positionInString % testPeriod, row.charAt(positionInString));
                    } else {
                        if(c != row.charAt(positionInString) && row.charAt(positionInString) != '?'){
                            periodIsValid = false;
                            break;
                        }
                    }
                }
                if(periodIsValid) {
                    result += testPeriod;
                    break;
                }
                periodIsValid = true;
            }
        }
        return result;
    }
}
