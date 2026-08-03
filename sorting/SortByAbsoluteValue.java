package collection.sorting;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortByAbsoluteValue {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                -10, 5, -3, 8, -1, 2, -7
        );

        numbers.sort(Comparator.comparingInt(Math::abs));

        System.out.println("Sorted by Absolute Value: " + numbers);
    }
}