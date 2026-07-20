package com.example.L85;

@FunctionalInterface
interface A{
    int add(int i, int j);
}
public class LambdaExpressionWithReturn {
    public static void main(String[] args) {
//        A obj = new A(){
//            public int add(int i, int j){
//                return i + j;
//            }
//        };

        A obj = ( i,  j) -> i+j;



        System.out.println(obj.add(5,6));
    }
}
