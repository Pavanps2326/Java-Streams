package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MaxMin {
    public static void main(String [] args){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

        Optional<Integer> max = numbers.stream().max(Comparator.naturalOrder());
        Optional<Integer> min = numbers.stream().min(Comparator.naturalOrder());

        max.ifPresent(m -> System.out.println("Max: " + m));
        max.ifPresent(m -> System.out.println("Min: " + m));
    }
}
