import java.io.IOException;
import java.lang.classfile.Instruction;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;

public class Day_05 {
    List<Button> buttons = new ArrayList<>();
    static void main() throws IOException {
        Day_05 d = new Day_05();
        //System.out.println(d.part_01());
        System.out.println(d.part_02());
    }
    String part_01() {
        //[5]
        buttons.add(new Button((a) -> a * 10 + 5));
        //[9]
        buttons.add(new Button((a) -> a * 10 + 9));
        //[*7]
        buttons.add(new Button((a) -> a * 7));
        //[*6]
        buttons.add(new Button((a) -> a * 6));
        //[1->9]
        buttons.add(new Button((a) -> {
            String input = a.toString();
            return Integer.parseInt(input.replace("1", "9"));
        }));
        //[bksp]
        buttons.add(new Button((a) -> a / 10));
        //[oct]
        buttons.add(new Button((a) -> Integer.parseInt(Integer.toString(a, 8))));
        //[/2]
        buttons.add(new Button((a) -> Math.floorDiv(a, 2)));
        //[0->8]
        buttons.add(new Button((a) -> {
            String input = a.toString();
            return Integer.parseInt(input.replace("0", "8"));
        }));

        Set<Integer> results = new HashSet<>();
        Set<Integer> results_tmp = new HashSet<>();
        results.add(0);
        for(int i = 0; i < 3; i++){
            for(Integer input : results){
                for(Button button : buttons){
                    results_tmp.add(button.apply(input));
                }
            }
            results.addAll(results_tmp);
        }
        buttons.clear();
        return results.stream().reduce(Integer::sum).toString();
    }
    String part_02() {
        //[5]
        buttons.add(new Button((a) -> a * 10 + 5 > 9999 ? a : a * 10 + 5));
        //[9]
        buttons.add(new Button((a) -> a * 10 + 9 > 9999 ? a :  a * 10 + 9));
        //[*7]
        buttons.add(new Button((a) -> a * 7 > 9999 ? a : a * 7));
        //[*6]
        buttons.add(new Button((a) -> a * 6 > 9999 ? a :  a * 6));
        //[1->9]
        buttons.add(new Button((a) -> {
            String input = a.toString();
            //Can't actually go over 9999 but idc
            int potentialResult = Integer.parseInt(input.replace("1", "9"));
            return potentialResult > 9999 ? a :  potentialResult;
        }));
        //[bksp]
        buttons.add(new Button((a) -> a / 10 > 9999 ? a : a / 10));
        //[oct]
        buttons.add(new Button((a) -> {
            int base_8 = Integer.parseInt(Integer.toString(a, 8));
            return base_8 > 9999 ? a : base_8;
        }));
        //[/2]
        buttons.add(new Button((a) -> Math.floorDiv(a, 2) > 9999 ? a : Math.floorDiv(a, 2)));
        //[0->8]
        buttons.add(new Button((a) -> {
            String input = a.toString();
            // See 1->9
            int potentialResult = Integer.parseInt(input.replace("0", "8"));
            return potentialResult > 9999 ? a :  potentialResult;
        }));

        Set<Integer> results = new HashSet<>();
        Set<Integer> results_tmp = new HashSet<>();
        results.add(0);
        do {
            for(Integer input : results){
                for(Button button : buttons){
                    results_tmp.add(button.apply(input));
                }
            }
            if(results.equals(results_tmp)) break;
            results.addAll(results_tmp);
        } while(true);
        buttons.clear();
        return results.stream().reduce(Integer::sum).toString();
    }


}
class Button{
    Function <Integer, Integer> function;
    public Button(Function <Integer, Integer> function) {
        this.function = function;
    }
    public Integer apply(Integer a){
        return function.apply(a);
    }
}

