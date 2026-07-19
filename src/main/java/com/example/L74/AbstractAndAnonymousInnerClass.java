package com.example.L74;
abstract class A{
    public abstract void show();
}

//class B extends A{
//    public void show() {
//        System.out.println("in B show");
//    }
//}


public class AbstractAndAnonymousInnerClass {
    public static void main(String[] args) {
//        A obj = new B();
//        obj.show();
        A obj = new A(){
            public void show(){
                System.out.println("in new show");
            }
        };
        obj.show();
    }
}
