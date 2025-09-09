package Arrays;

import java.util.Scanner;
import java.util.stream.IntStream;

public class outputOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = new int[7];

        for(int i=0;i<=6;i++) {
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<=0;i++)
            System.out.println(arr[i]+ " ");

//      int  x = sc.nextInt();
//        arr[0] = 10;
//        arr[1] = 20;
//        arr[2] = 30;
//        arr[3] = 40;
//        arr[4] = 50;
//        arr[5] = 60;
//        arr[6] = 70;
        // output -> loop
        for(int i=0;i<=6;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
