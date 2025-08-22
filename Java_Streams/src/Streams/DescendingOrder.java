package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DescendingOrder {

    public static void main (String[] args){
//        List<Integer> Numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

       List<Integer> Numbers = Arrays.asList(9,8,7,6,5,4,3,2);


//        List<Integer> Descending = Numbers.stream()
//                .sorted(Comparator.reverseOrder())
//                .collect(Collectors.toList());
//
//        System.out.println(Descending);

        List<Integer> Ascending = Numbers.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(Ascending);
    }
}
// Both Ascending and Descending in same program.