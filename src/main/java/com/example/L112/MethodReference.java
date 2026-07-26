package com.example.L112;

import java.util.Arrays;
import java.util.List;

public class MethodReference {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Chynara", "Ulan");

//        List<String> upperCaseNames =
//                names.stream()
//                        .map(i -> i.toUpperCase())
//                        .toList();
//        System.out.println(upperCaseNames);
        List<String> upperCaseNames =
                names.stream()
                        .map(String::toUpperCase)
                        .toList();

        upperCaseNames.forEach(System.out::println);

    }
}
