import java.io.IOException;
import java.util.*;

public class Day_03 {
    String[] input;
    List<Tuple<Integer, Integer>> positions = new ArrayList<>();
    static void main() throws IOException {
        Day_03 d = new Day_03();
        d.input = FileReader.readFileByRows("inputs/day_03.txt");
        d.translateInputToTuples();
        System.out.println(d.part_01());
        System.out.println(d.part_02());
    }
    void translateInputToTuples(){
        for(int i = 0; i < input.length; i++){
            char[]  c = input[i].toCharArray();
            for(int j = 0; j < c.length; j++){
                if(c[j] == '#'){
                    positions.add(new Tuple<>(j, i));
                }
            }
        }
    }
    int part_01(){
        int result = 0;
        // We only consider each tuple as the top left corner to avoid duplicates.
        for (Tuple<Integer, Integer> topLeftCorner : positions) {
            //As such we need all tuples that are to the right of it, on the same row
            List<Tuple<Integer, Integer>> candidates = positions.stream().filter(t -> t.first > topLeftCorner.first && Objects.equals(t.second, topLeftCorner.second)).toList();
            for(Tuple<Integer, Integer> topRightCorner : candidates){
                int sideLength = topRightCorner.first - topLeftCorner.first;
                //Determine whether the candidate forms a square, by finding the other needed coordinates
                Optional<Tuple<Integer, Integer>> bottomLeftCorner = positions.stream().filter(t -> Objects.equals(t.first, topLeftCorner.first) && t.second == topRightCorner.second + sideLength).findFirst();
                if(bottomLeftCorner.isEmpty()) continue;
                Optional<Tuple<Integer, Integer>> bottomRightCorner = positions.stream().filter(t -> Objects.equals(t.first, topRightCorner.first) && t.second == topRightCorner.second + sideLength).findFirst();
                if(bottomRightCorner.isEmpty()) continue;
                result += 1;
            }
        }
        return result;
    }
    int part_02(){
        int result = 0;
        for (Tuple<Integer, Integer> topLeftCorner : positions) {
            //A candidate in this exercise is any # in a large rectangle with the topLeftCorner as its top left corner
            List<Tuple<Integer, Integer>> candidates = positions.stream().filter(t -> t.first > topLeftCorner.first && t.second >= topLeftCorner.second).toList();
            for(Tuple<Integer, Integer> topRightCorner : candidates){
                int distanceX  = Math.abs(topLeftCorner.first - topRightCorner.first);
                int distanceY = Math.abs(topLeftCorner.second - topRightCorner.second);
                Tuple<Integer, Integer> expectedBottomRightCorner = new Tuple<>(topRightCorner.first - distanceY, topRightCorner.second + distanceX);
                Tuple<Integer, Integer> expectedBottomLeftCorner = new Tuple<>(expectedBottomRightCorner.first - distanceX, expectedBottomRightCorner.second - distanceY);

                Optional<Tuple<Integer, Integer>> bottomLeftCorner = positions.stream().filter(t -> Objects.equals(t.first, expectedBottomLeftCorner.first) && Objects.equals(t.second, expectedBottomLeftCorner.second)).findFirst();
                Optional<Tuple<Integer, Integer>> bottomRightCorner = positions.stream().filter(t -> Objects.equals(t.first, expectedBottomRightCorner.first) && Objects.equals(t.second, expectedBottomRightCorner.second)).findFirst();

                if(bottomLeftCorner.isEmpty() || bottomRightCorner.isEmpty()) continue;
                result += 1;
            }
        }
        return result;
    }
}