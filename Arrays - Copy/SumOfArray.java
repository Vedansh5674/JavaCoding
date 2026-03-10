class SumOfArray{
    public static void main(String[] args) {
        int[] arr = {100, 20, 30, 40, 50, 60, 70, 80, 90, 100, 23, 55, 66, 78};
        int n = arr.length;
        int sum = 0;
        
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        
        System.out.println( sum);
    }
}