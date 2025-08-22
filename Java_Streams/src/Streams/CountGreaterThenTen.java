package Streams;

import java.util.Arrays;
import java.util.List;

public class CountGreaterThenTen {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(5, 12, 7, 18, 25, 9, 3);
        long CountGreaterThenTen = numbers.stream()
                .filter(n -> n>10)
                .count();
        System.out.println("Count of numbers > 10: " + CountGreaterThenTen);
    }
}
