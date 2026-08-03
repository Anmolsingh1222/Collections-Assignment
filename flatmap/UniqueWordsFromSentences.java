package collection.flatmap;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UniqueWordsFromSentences {

    public static void main(String[] args) {

        List<String> sentences = Arrays.asList(
                "Java is powerful",
                "Java Stream API",
                "Stream API is easy"
        );

        List<String> uniqueWords = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Unique Words: " + uniqueWords);
    }
}