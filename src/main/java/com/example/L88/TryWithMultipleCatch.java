package com.example.L88;

public class TryWithMultipleCatch {
    public static void main(String[] args) {
        int i = 2;
        int j = 0;

        int nums[] = new int[5];
        String str = null;

        try {
            j = 18 / i;
            System.out.println(str.length());
            System.out.println(nums[5]);
        } catch (ArithmeticException e) {
            System.out.println("cannot divide by 0 " + e);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("index out" + e);
        } catch (Exception e){
            System.out.println("Something went wrong" + e);
        }

        System.out.println(j);

        System.out.println("Bye");
    }
}
