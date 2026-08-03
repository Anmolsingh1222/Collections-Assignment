package collection.flatmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FlattenMapOfLists {

    public static void main(String[] args) {

        Map<String, List<Integer>> map = new HashMap<>();

        map.put("Even", Arrays.asList(2, 4, 6));
        map.put("Odd", Arrays.asList(1, 3, 5));
        map.put("Prime", Arrays.asList(7, 11, 13));

        List<Integer> flattenedList = map.values()
                .stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println("Flattened List: " + flattenedList);
    }
}