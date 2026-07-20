package com.example.L84;

@FunctionalInterface
interface A{
    void show(int i);
}


public class LambdaExpression {
    public static void main(String[] args) {
//      A obj = new A(){
//           public void show(){
//               System.out.println("in show");
//           }
//       };

        //lambda can be used only with functional interfaces
        A obj = i -> System.out.println("in show " + i);
        obj.show(5);
    }
}
