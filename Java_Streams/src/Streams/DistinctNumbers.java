package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctNumbers {
    public static void main(String[] args){

        List<Integer> Numbers = Arrays.asList(1,2,2,3,3,4,5,6,7,8,8,9,10,12,11,13);

        List<Integer> DistinctNumbers = Numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(DistinctNumbers);
    }
}
