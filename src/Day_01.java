import java.io.IOException;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class Day_01 {
    public String[] input;

    static void main() throws IOException {
        Day_01 d = new Day_01();
        d.input = FileReader.readFileByRows("inputs/day_01.txt");
        System.out.println(d.Part_01());
        System.out.println(d.Part_02());
    }

    int Part_01() {
        return Arrays.stream(input).collect(groupingBy(Integer::parseInt)).values().stream().map(a -> new AbstractMap.SimpleEntry<>(a.getFirst(), a.size())).sorted((a, b) -> b.getValue() - a.getValue()).limit(3).map(AbstractMap.SimpleEntry::getKey).map(Integer::parseInt).reduce(1, (a, b) -> a * b);
    }

    int Part_02() {
        return Arrays.stream(input).collect(groupingBy(Integer::parseInt)).values().stream().map(a -> new AbstractMap.SimpleEntry<>(a.getFirst(), a.size())).sorted(Comparator.comparingInt(AbstractMap.SimpleEntry::getValue)).limit(3).map(AbstractMap.SimpleEntry::getKey).map(Integer::parseInt).reduce(1, (a, b) -> a * b);
    }
}
