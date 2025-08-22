package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCase {

    public static void main(String [] args){
        List<String> words = Arrays.asList ("Apple", "Banana", "cherry");

        List<String> upperCaseWords = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upperCaseWords);

    }
}
// Converting strings to upper case.