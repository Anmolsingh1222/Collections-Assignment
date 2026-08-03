package collection.flatmap;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenListOfArrays {

    public static void main(String[] args) {

        List<String[]> list = Arrays.asList(
                new String[]{"Java", "Spring"},
                new String[]{"React", "SQL"},
                new String[]{"Docker", "Git", "Maven"}
        );

        List<String> flattenedList = list.stream()
                .flatMap(Arrays::stream)
                .collect(Collectors.toList());

        System.out.println("Flattened List: " + flattenedList);
    }
}