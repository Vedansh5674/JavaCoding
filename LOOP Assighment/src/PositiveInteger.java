import java.util.Scanner;

public class PositiveInteger {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: positive integer n
        System.out.print("Enter a positive integer: ");
        int n = scanner.nextInt();

        // Validate input
        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            // Method 1: Using formula n*(n+1)/2
            int sumFormula = n * (n + 1) / 2;

            // Method 2: Using loop
            int sumLoop = 0;
            for (int i = 1; i <= n; i++) {
                sumLoop += i;
            }

            // Output results
            System.out.println("Sum using formula: " + sumFormula);
            System.out.println("Sum using loop: " + sumLoop);
        }

        scanner.close();
    }
}
