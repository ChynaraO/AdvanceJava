package com.example.L94;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;

public class TryWithResources {
    public static void main(String[] args) throws IOException {
        int num = 0;
        int j = 0;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            num = Integer.parseInt(br.readLine());
            System.out.println(num);
        }
    }

}
