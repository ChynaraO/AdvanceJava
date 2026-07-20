package com.example.L92;
class A{
    public void show() throws ClassNotFoundException{
            Class.forName("Demo");
    }
}

public class DuckingExceptionUsingThrows {
    public static void main (String[] args) {
        A obj = new A();
        try {
            obj.show();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
