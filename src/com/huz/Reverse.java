package com.huz;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to get reverse : ");
        int num = sc.nextInt();
        int result = 0;

        boolean isNegative = num < 0;
        if(isNegative){
            num = -num;
        }

        while(num > 0){
            int rem = num  % 10;
            num=num/10;
            result = result*10 + rem;
        }
        if(isNegative){
            result = -result;
        }
        System.out.println(result);




    }
}
