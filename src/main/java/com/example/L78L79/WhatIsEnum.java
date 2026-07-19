package com.example.L78L79;

enum Status{
    RUNNING,
    FAILED,
    PENDING,
    SUCCESS;
}
public class WhatIsEnum {
    public static void main(String[] args) {
        Status s = Status.SUCCESS;
        System.out.println(s);
        System.out.println(s.ordinal());

        Status[] ss = Status.values();
        for (Status status : ss) {
            System.out.println(status + ": " + status.ordinal());
        }
        Status status = Status.PENDING;
        switch (status) {
            case RUNNING -> System.out.println("All Good");
            case FAILED -> System.out.println("Try again");
            case PENDING -> System.out.println("Please wait");
            default -> System.out.println("Done");
        }
    }
}
