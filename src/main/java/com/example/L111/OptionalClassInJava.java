package com.example.L111;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalClassInJava {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Chynara", "Ulanbek");

//        Optional<String> name = names.stream()
//                .filter(n -> n.contains("e"))
//                .findFirst();
//        System.out.println(name.orElse("Not found"));

        String name = names.stream()
                .filter(n -> n.contains("e"))
                .findFirst().orElse("Not found");
        System.out.println(name);

    }
}
