package com.example.L73;
class A{
    public void show(){
        System.out.println("in A show");
    }
}

//class B extends A{
//    public void show(){
//        System.out.println("in B show");
//    }
//}

public class AnonymousInnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

//        //to override the behaviour of show
//        A obj1 = new B();
//        obj1.show();

        A obj1 = new A()
            //anonymous class
        {
            public void show(){
                System.out.println("in new show");
            }
        };
        obj1.show();

    }
}
