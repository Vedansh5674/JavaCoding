package PatternPrinting;

import java.util.Scanner;

public class StarTriangleHorizontallyFlipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  :");
        int m = sc.nextInt();

        int n = sc.nextInt();

        for (int i = 0; i <=m ; i++) {
            for (int j = 1; j <=n+1-i ; j++) {
                System.out.print("*" +" ");

            }
            System.out.println();

        }
    }
}



