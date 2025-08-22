package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SecondHighest {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(10, 30, 20, 50, 40, 50, 30);
        Optional<Integer> secondHighest = numbers.stream()
                .distinct()
                .sorted((a, b) -> b - a)  // descending order
                .skip(1)
                .findFirst();

        secondHighest.ifPresent(n -> System.out.println("Second highest number: " + n));
    }
}
