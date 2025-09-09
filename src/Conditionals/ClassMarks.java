package Conditionals;

import java.util.Scanner;

public class ClassMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ist marks:");
        int n = sc.nextInt();

        if(n>=81) System.out.println("Very Good");
        else if (n >=61) System.out.println("Average");

        else
           if (n<=40) System.out.println("Fail");

        }
    }
