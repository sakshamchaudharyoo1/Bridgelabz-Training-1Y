import java.util.Scanner;

public class MinMaxThreeNumbers {

    // Method to find smallest and largest
    public static void findMinMax(int a, int b, int c) {
        int smallest = a;
        int largest = a;

        // Check for smallest
        if (b < smallest) {
            smallest = b;
        }
        if (c < smallest) {
            smallest = c;
        }

        // Check for largest
        if (b > largest) {
            largest = b;
        }
        if (c > largest) {
            largest = c;
        }

        // Display result
        System.out.println("Smallest number: " + smallest);
        System.out.println("Largest number: " + largest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter three numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        // Method call
        findMinMax(num1, num2, num3);

        sc.close();
    }
}