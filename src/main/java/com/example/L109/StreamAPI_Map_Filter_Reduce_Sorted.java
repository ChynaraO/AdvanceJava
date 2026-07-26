package com.example.L109;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamAPI_Map_Filter_Reduce_Sorted {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,7,3,2,6);

//        Function<Integer, Integer> fun = n -> n*2;


        Stream<Integer> sortedVlues = nums.stream()
                .filter(n-> n% 2 ==0)
                .sorted();
//
        sortedVlues.forEach(n -> System.out.println(n));
    }
}
