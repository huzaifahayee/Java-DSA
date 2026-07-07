package com.huz;

import java.util.Scanner;

public class CountNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number ( big ) : ");
        int num = sc.nextInt();
        System.out.print("Enter a digit to find : ");
        int digitToFind = sc.nextInt();


        int count = 0;
        while(num > 0){
            int rem = num % 10;
            if(rem == digitToFind)
            {
                count++;
            }
            num = num/10;
        }

        if(count == 0){
            System.out.print("There is no occurence of " + digitToFind);
        }
        else {

            System.out.print("The occurence of the digit is " + count);

        }
    }
}
