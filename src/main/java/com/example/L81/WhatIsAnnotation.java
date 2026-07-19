package com.example.L81;

class A{
    public void show(){
        System.out.println("in A show");
    }
}

class B extends A{
    @Override
    public void show(){
        System.out.println("in B show");
    }
}
public class WhatIsAnnotation {

    public static void main(String[] args) {

        B obj = new B();
        obj.show();
    }
}
