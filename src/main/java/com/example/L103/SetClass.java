package com.example.L103;

import java.util.*;


public class SetClass {
    public static void main(String[] args) {
        Collection <Integer> nums = new HashSet<Integer>();
        nums.add(5);
        nums.add(6);
        nums.add(8);
        nums.add(2);
        Iterator<Integer> values = nums.iterator();
        while (values.hasNext())
            System.out.println(values.next());

//        for (int n : nums){
//            System.out.println(n);
//        }

        Set<Integer> nums1 = new TreeSet<Integer>();
        nums1.add(56);
        nums1.add(66);
        nums1.add(88);
        nums1.add(22);



        for (int n : nums1){
            System.out.println(n);
        }
    }
}
