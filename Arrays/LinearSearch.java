
import java.util.Scanner;


class LinearSearch{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the target element :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of  array :");
        boolean flag = false; 
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if(arr[i] == n) {
                flag = true; // Element found
                break; // Exit the loop after finding the element
            }
        }
        if(flag==true) {
            System.out.println("Element found in the array");
        } 
                return; // Exit after finding the first occurrence
            }
            
            
        }

    
