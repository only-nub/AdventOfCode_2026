import java.io.IOException;

public class Day_02 {
    String[] input_1;
    String input_2;
    static void main() throws IOException {
        Day_02 d = new Day_02();
        System.out.println(d.part_01());
        System.out.println(d.part_02());
    }
    Day_02() throws IOException {
        this.input_1 = FileReader.readFileByRows("inputs/day_02.txt")[0].split("");
        this.input_2 = FileReader.readFileByRows("inputs/day_02.txt")[0];
    }
    int part_01(){
        int result = 0;
        char latestInstruction = 'r';
        final int MAXIMUM_DISTANCE = 6;
        char currentInstruction;
        String seq = "roygbv";
        for(String instruction : input_1){
            currentInstruction = instruction.charAt(0);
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
        int amount_of_r = 0;
        int amount_of_v = 0;
        int amount_of_b = 0;
        int amount_of_g = 0;
        int amount_of_y = 0;
        int amount_of_o = 0;
        char[] inputs = input_2.toCharArray();
        for(char c : inputs){
           switch(c){
               case 'r' -> amount_of_r++;
               case 'v' -> amount_of_v++;
               case 'b' -> amount_of_b++;
               case 'g' -> amount_of_g++;
               case 'y' -> amount_of_y++;
               case 'o' -> amount_of_o++;
           }
        }
        StringBuilder newInput = new StringBuilder();
        newInput.repeat("r", Math.max(0, amount_of_r));
        newInput.repeat("v", Math.max(0, amount_of_v));
        newInput.repeat("b", Math.max(0, amount_of_b));
        newInput.repeat("g", Math.max(0, amount_of_g));
        newInput.repeat("y", Math.max(0, amount_of_y));
        newInput.repeat("o", Math.max(0, amount_of_o));
        input_1 = newInput.toString().split("");
        return part_01();
    }
}
