import java.io.IOException;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class Day_06 {
    String[] input;
    List<Tuple<Integer, Integer>> edges = new ArrayList<>();
    Map<Integer, Integer> occurrences = new HashMap<>();
    Map<Integer, Integer> nodesWithDistances = new HashMap<>();
    List<Map<Integer, Integer>> nodesWithDistancesTimesFour = new ArrayList<>();
    static void main() throws IOException {
        Day_06 d = new Day_06();
        d.part_01();
    }
    public Day_06() throws IOException {
        input = FileReader.readFileByRows("inputs/day_06.txt");
        for(String line : input) {
            String[] values = line.split("-");
            int nodeId = Integer.parseInt(values[0]);
            String[] secondHalf =  values[1].split(",");
            for(int i = 0; i < secondHalf.length; i++){
                if(nodeId > Integer.parseInt(secondHalf[i])){
                    edges.add(new Tuple<>(Integer.parseInt(secondHalf[i]), nodeId));
                } else {
                    edges.add(new Tuple<>(nodeId, Integer.parseInt(secondHalf[i])));
                }
            }
        }
        System.out.println("Nodes: " + edges);
    }
    private void part_01(){
        edges.forEach(a -> {
            occurrences.merge(a.first, 1, Integer::sum);
            occurrences.merge(a.second, 1, Integer::sum);
        });

        System.out.println("Occurrences: " + occurrences);

        int[] corners = occurrences.entrySet().stream()
                .filter(e -> e.getValue() == 2)
                .mapToInt(Map.Entry::getKey)
                .toArray();

        for(int corner : corners){
            nodesWithDistancesTimesFour.add(createDiagram(corner));
        }
        var keys = nodesWithDistancesTimesFour.getFirst().keySet();
        for(int key : keys){
            int dist = nodesWithDistancesTimesFour.getFirst().get(key);
            boolean isEqual = true;
            for(var list :  nodesWithDistancesTimesFour){
                if(dist != list.get(key)){
                    isEqual = false;
                }
            }
            if(isEqual){
                System.out.println(key + " " + dist);
                break;
            }
        }

    }
    private Map<Integer, Integer> createDiagram(int currentNode) {
        Map<Integer, Integer> nodesWithDistances = new HashMap<>();
        int currentDistance = 1;
        List<Integer> newNodesForIterator = new ArrayList<>();
        List<Integer> newNeighbours = new ArrayList<>();
        newNodesForIterator.add(currentNode);
        boolean diagramGotExpanded = false;
        do {
            diagramGotExpanded = false;
            Iterator<Integer> newNodesIterator = newNodesForIterator.iterator();
            while (newNodesIterator.hasNext()) {
                int nodes = newNodesIterator.next();
                newNodesIterator.remove();
                Integer[] neighbours = neighbours(nodes);
                for (Integer neighbour : neighbours) {
                    if (!nodesWithDistances.containsKey(neighbour)) {
                        diagramGotExpanded = true;
                        nodesWithDistances.put(neighbour, currentDistance);
                        newNeighbours.add(neighbour);
                    }
                }
            }
            newNodesForIterator.clear();
            newNodesForIterator.addAll(newNeighbours);
            newNeighbours.clear();
            currentDistance++;
        } while (diagramGotExpanded);
        return nodesWithDistances;
    }
    private Integer[] neighbours(int nodeId){
        return edges.stream().filter(a -> a.first == nodeId || a.second == nodeId).map(a -> a.first == nodeId ? a.second : a.first).toArray(Integer[]::new);
    }
}
