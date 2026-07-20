package com.example.L91;
class ChynarException extends Exception{
    public ChynarException(String s){
        super(s);
    }
}

public class CustomException {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        try {
            j = 18/i;
            if(j == 0)
                throw new ChynarException("I don't want to print 0");
        } catch (ChynarException e ){
            System.out.println("custom exception " + e);
        }
    }
}
