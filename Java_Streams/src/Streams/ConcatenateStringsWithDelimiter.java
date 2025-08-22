package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConcatenateStringsWithDelimiter {

    public static void main (String[] args){
        List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie", "Angela", "Brian");
        String results = names.stream()
                .collect(Collectors.joining(", ")); // Delimiter: comma + space
        System.out.println(results);
    }
}
