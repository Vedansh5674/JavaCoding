import java.util.Arrays;
public class CopyOfArrays {
    public static void main(String[] args) {
        int[] arr = {30,10,20,35,89,40};
        for(int element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
        int[] nums = Arrays.copyOf(arr, arr.length);
        for(int i= 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

    }
}
