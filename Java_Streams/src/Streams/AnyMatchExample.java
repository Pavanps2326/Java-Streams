package Streams;

import java.util.Arrays;
import java.util.List;

public class AnyMatchExample {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date");

        String search = "banana";

        boolean exists = fruits.stream()
                .anyMatch(fruit -> fruit.equals(search));

        System.out.println("Contains '" + search + "': " + exists);
    }
}
