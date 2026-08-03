package collection.advancemapping1;

import java.util.Arrays;
import java.util.List;

public class LongestStringLength {

    public static void main(String[] args) {

        List<String> languages = Arrays.asList(
                "Java",
                "SpringBoot",
                "Collection",
                "Microservices",
                "SQL"
        );

        int longestLength = languages.stream()
                .mapToInt(String::length)
                .max()
                .orElse(0);

        System.out.println("Length of the longest string: " + longestLength);
    }
}