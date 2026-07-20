package com.example.L87;

public class ExceptionHandlingUsingTryCatch {
    /*
    Statements:
        normal
        critical
     */
    public static void main(String[] args) {
        int i = 0;
        //int j = 18/i; //ArithmeticException: / by zero
        //execution stops when divided by 0

        int j = 0;
        try{
            j = 18/i;
        } catch (Exception e)
        {
            System.out.println("something went wrong");
        }

        System.out.println(j);

        System.out.println("Bye");
    }
}
