package com.example.L101L102;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionAPIArrayList {
    public static void main(String[] args) {
//        Collection<Integer> nums = new ArrayList<Integer>();
        List<Integer> nums = new ArrayList<Integer>();
        nums.add(5);
        nums.add(6);
        nums.add(8);
        nums.add(2);
//        nums.add("6");
        System.out.println(nums.indexOf(5));

        for (int n : nums){
            System.out.println(n);
        }

    }
}
