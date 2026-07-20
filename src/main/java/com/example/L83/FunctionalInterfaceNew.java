package com.example.L83;

@FunctionalInterface
interface A{
    void show();
}

//class B implements A{
//    public void show(){
//        System.out.println("in B show");
//    }
//}

public class FunctionalInterfaceNew {
    public static void main(String[] args) {
//        A obj = new B();
        A obj = new A(){
            public void show(){
                System.out.println("in show");
            }
        };
        obj.show();
    }
}
