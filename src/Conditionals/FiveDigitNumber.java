package Conditionals;

import java.util.Scanner;

public class FiveDigitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        if(n>999 && n>10000)
            System.out.println("Five digit number:");
        else System.out.println("Not a Five digit number:");

    }

}


