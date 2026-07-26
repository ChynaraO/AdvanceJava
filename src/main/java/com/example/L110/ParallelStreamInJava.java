package com.example.L110;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParallelStreamInJava {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(1000);
//        nums.add(0);
        int size = 10_000;
        Random random = new Random();
        for(int i = 1;i<=size; i++ )
            nums.add(random.nextInt(100));

//        System.out.println(nums);
//        int sum = nums.stream()
//                .map(i -> {
//                    try{
//                        Thread.sleep(1);
//                    } catch (Exception e){
//                    }
//                    return i*2;
//                })
//                .reduce(0, (c, e) -> c+e);
//        System.out.println(sum);

        long startSeq = System.currentTimeMillis();
        int sum2 = nums.stream()
                .map(i -> {
                    try{
                        Thread.sleep(1);
                    } catch (Exception e){
                    }
                    return i*2;
                })
                .mapToInt(i -> i)
                .sum();
        long endSeq = System.currentTimeMillis();

        long startPara = System.currentTimeMillis();

        int sum3 = nums.parallelStream()
                .map(i -> {
                    try{
                        Thread.sleep(1);
                    } catch (Exception e){
                    }
                    return i*2;
                })
                .mapToInt(i -> i)
                .sum();
        long endPara = System.currentTimeMillis();

        System.out.println(sum2+ " "+ sum3);
        System.out.println("Seq: " + (endSeq-startSeq));
        System.out.println("Para: " + (endPara-startPara));
    }
}
