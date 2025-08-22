package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortStrings {

    public static void main(String[] args){
        List<String> Names = Arrays.asList("Pavan", "Rajesh", "Yatheesh","Nandu");

        List<String> SortedNames = Names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(SortedNames);
    }
}
