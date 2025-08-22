package Streams;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LoweCase {

    public static void main(String[] args){
        List<String> words = Arrays.asList("Apple", "Banana", "Cherry");

        List<String> LowerCaseWords = words.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toList());
        System.out.println(LowerCaseWords);

    }
}
