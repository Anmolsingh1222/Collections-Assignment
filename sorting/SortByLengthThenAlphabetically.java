package collection.sorting;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortByLengthThenAlphabetically {

    public static void main(String[] args) {

        List<String> languages = Arrays.asList(
                "Java",
                "C",
                "Python",
                "Go",
                "Spring",
                "React",
                "SQL"
        );

        languages.sort(
                Comparator.comparingInt(String::length)
                        .thenComparing(String::compareTo)
        );

        System.out.println("Sorted List: " + languages);
    }
}