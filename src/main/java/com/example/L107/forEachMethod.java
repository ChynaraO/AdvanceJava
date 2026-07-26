package com.example.L107;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class forEachMethod {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,7);
//        Consumer<Integer> con =  integer ->
//                System.out.println(integer);
//        nums.forEach(con);
        nums.forEach(integer ->
                System.out.println(integer));

    }
}
