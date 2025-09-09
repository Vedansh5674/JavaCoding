package Conditionals;

import java.util.Scanner;

public class evenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Emter a number:");
        int n  = sc.nextInt();
        if(n%2==0) {
            System.out.println("Even");
            if (n%1==0) {
                System.out.println("Odd");
            }
        }

    }
}
