package com.example.L90;

public class ExceptionThrowKeyword {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if(j == 0)
                throw new ArithmeticException("I don't want to print 0");
        } catch (ArithmeticException e) {
            System.out.println("cannot divide by 0 " + e);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("index out" + e);
        } catch (Exception e){
            System.out.println("Something went wrong" + e);
        }

        System.out.println(j);

        System.out.println("Bye");
    }
}
