package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class AverageOfNumbers {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

        OptionalDouble AvgOfNumbers = numbers.stream()
                .mapToInt(Integer::intValue)
                .average();

        AvgOfNumbers.ifPresent(avg -> System.out.println("Average: " + avg));


    }
}
