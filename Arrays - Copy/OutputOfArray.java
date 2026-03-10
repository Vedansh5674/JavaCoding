
import java.util.Scanner;

public class OutputOfArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] arr = new int[7];
            // int x = sc.nextInt();
            // Initializing individual elements
            // arr[0] = 100;
            // arr[1] = 20;
            // arr[2] = 30;
            // arr[3] = 40;
            // arr[4] = 50;
            // arr[5] = 60;
            // arr[6] = 70;

            for(int i =0; i<=6; i++){
                arr[i] = sc.nextInt();
            }
            

            // Output updated array elements
            for(int i=0; i<=6;i++){
                System.out.print(arr[i] + " ");
            }
            // System.out.print(arr[6] + " ");
            // System.out.print(arr[2] + " ");
            // System.out.print(arr[3] + " ");
            // System.out.print(arr[4] + " ");
        }
    }


}
