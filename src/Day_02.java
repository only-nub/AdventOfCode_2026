import java.io.IOException;
import java.util.Arrays;

public class Day_02 {
    Character[] input;
    static void main() throws IOException {
        Day_02 d = new Day_02();
        System.out.println(d.part_01());
        System.out.println(d.part_02());
    }
    Day_02() throws IOException {
        this.input = Arrays.stream(FileReader.readFileByRows("inputs/day_02.txt")[0].split(""))
                    .map(a -> a.charAt(0)).toArray(Character[]::new);
    }
    int part_01(){
        int result = 0;
        char latestInstruction = 'r';
        final int MAXIMUM_DISTANCE = 6;
        char currentInstruction;
        String seq = "roygbv";
        for(Character c : input){
            currentInstruction = c;
            if(currentInstruction == latestInstruction) {
                result += MAXIMUM_DISTANCE;
            } else {
                int index_of_latest = seq.indexOf(latestInstruction);
                int index_of_current = seq.indexOf(currentInstruction);
                if(index_of_current > index_of_latest) {
                    result += index_of_current - index_of_latest;
                } else {
                    result += MAXIMUM_DISTANCE - (index_of_latest - index_of_current);
                }
                latestInstruction = currentInstruction;
            }
        }
        return result;
    }
    int part_02(){
        input = Arrays.stream(input)
                .sorted((a, b) -> assignValueToChar(b) - assignValueToChar(a))
                .toArray(Character[]::new);
        return part_01();
    }

    int assignValueToChar(char i){
        return switch (i) {
            case 'r' -> 10;
            case 'v' -> 9;
            case 'b' -> 8;
            case 'g' -> 7;
            case 'y' -> 6;
            case 'o' -> 5;
            default -> 0;
        };
    }
}
