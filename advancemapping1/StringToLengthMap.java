package collection.advancemapping1;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringToLengthMap {

    public static void main(String[] args) {

        List<String> languages = Arrays.asList(
                "Java",
                "Python",
                "SpringBoot",
                "React",
                "SQL"
        );

        Map<String, Integer> stringLengthMap = languages.stream()
                .collect(Collectors.toMap(
                        str -> str,
                        String::length
                ));

        System.out.println(stringLengthMap);
    }
}