package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NameStartsWithA {

    public static void main (String [] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie", "Angela", "Brian");

        List<String> StartsWithA = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(StartsWithA);

    }
}
