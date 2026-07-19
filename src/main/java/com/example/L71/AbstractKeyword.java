package com.example.L71;

abstract class Car{

    public abstract void drive();
    public abstract void fly();
    public void playMusic(){
        System.out.println("play music");
    }

}

class WagonR extends Car{

    public void drive() {
        System.out.println("Driving ...");
    }
    public void fly(){
        System.out.println("Flying...");
    }
}


public class AbstractKeyword {
    public static void main(String[] args) {
        Car obj = new WagonR();
        obj.drive();
        obj.playMusic();
        obj.fly();

    }
}
