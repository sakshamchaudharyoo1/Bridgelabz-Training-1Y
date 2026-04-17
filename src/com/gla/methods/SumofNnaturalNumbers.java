import java.util.Scanner;

public class SumOfNaturalNumbers {

    // Method to calculate sum using loop
    public static int findSum(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Method call
        int result = findSum(n);

        // Output
        System.out.println("Sum of first " + n + " natural numbers is: " + result);

        sc.close();
    }
}