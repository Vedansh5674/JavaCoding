package Loops;

import java.util.Scanner;

public class CompositeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();


        for (int i = 2; i <= n - 1; i++) {

            if (n % 1 == 0) {
                System.out.println("Composite Numbers");
                break;
            }

        }
    }


}