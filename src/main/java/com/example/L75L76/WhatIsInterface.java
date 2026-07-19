package com.example.L75L76;
//abstract class A{
//    public abstract void show();
//    public abstract void config();
//}

interface A{
    int age = 6;  //final static
    String area = "";
    void show();
    void config();
}
interface X{
    void run();
}

interface Y extends X{

}
class B implements A, Y{
    public void show() {
        System.out.println("in show");
    }

    public void config() {
        System.out.println("in config");
    }

    public void run(){
        System.out.println("running");
    }
}

public class WhatIsInterface {
    public static void main(String[] args) {
        A obj;
        obj = new B();
        obj.config();
        obj.show();
//        A.age = 7;
        System.out.println(A.age);

        X obj1 = new B();
        obj1.run();
    }
}
