package com.example.L77;
interface Computer{
    void code();
}

class Laptop implements Computer{
    public void code(){
        System.out.println("code, compile, run");
    }
}

class Desktop implements Computer{
    public void code(){
        System.out.println("code, compile, run: Faster");
    }
}
class Developer{
    public void devApp(Computer laptop){
        System.out.println("coding...");
        laptop.code();
    }
}
public class NeedOfInterface {
    public static void main(String[] args) {
        Computer laptop = new Laptop();
        Computer desktop = new Desktop();
        Developer chynara = new Developer();
        chynara.devApp(desktop);
    }
}
