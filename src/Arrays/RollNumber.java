package Arrays;

public class RollNumber {
    public static void main(String[] args) {
        int[] arr = {10,20,30,45,56,43,23,21};
        int n = arr.length;
        for (int i = 0; i <n ; i++) {
            if(arr[i]<35) System.out.println(i + "");

        }
    }
}
