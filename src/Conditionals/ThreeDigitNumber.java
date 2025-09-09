package Conditionals;

import java.util.Scanner;

public class ThreeDigitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        if(n>99 && n>1000)
            System.out.println("Three digit number:");
    else System.out.println("Not a three digit number:");

    }

}
