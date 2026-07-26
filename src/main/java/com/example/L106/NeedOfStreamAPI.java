package com.example.L106;

import java.util.Arrays;
import java.util.List;

public class NeedOfStreamAPI {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,7);
        System.out.println(nums);
        //option 1
        for(int i = 0; i<nums.size(); i++){
            System.out.println(nums.get(i));
        }
        //option2
        nums.forEach(n -> System.out.println(n));

        //option 3
         int sum = 0;
        for(int n: nums){
            if(n%2==0)
                sum = sum+n;
        }


    }
}
