package com.huz;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int prev = 0;
        int curr = 1;
        int count = 2;

        while (count <= num){
            int temp = curr;
            curr = curr + prev;
            prev = temp;
            count++;
        }
        System.out.println(curr);
    }
}
