import java.util.Scanner;

public class BasicPrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Welcome to Bridgelabz!
        System.out.println("1. Welcome to Bridgelabz!");
        System.out.println("Welcome to Bridgelabz!\n");

        // 2. Add Two Numbers
        System.out.println("2. Add Two Numbers");
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        System.out.println("Sum = " + (num1 + num2) + "\n");

        // 3. Celsius to Fahrenheit Conversion
        System.out.println("3. Celsius to Fahrenheit Conversion");
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Fahrenheit = " + fahrenheit + "\n");

        // 4. Area of a Circle
        System.out.println("4. Area of a Circle");
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.println("Area = " + area + "\n");

        // 5. Volume of a Cylinder
        System.out.println("5. Volume of a Cylinder");
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        System.out.print("Enter height: ");
        double height = sc.nextDouble();
        double volume = Math.PI * r * r * height;
        System.out.println("Volume = " + volume + "\n");

        // Self Problems

        // 1. Calculate Simple Interest
        System.out.println("6. Calculate Simple Interest");
        System.out.print("Enter Principal: ");
        double principal = sc.nextDouble();
        System.out.print("Enter Rate: ");
        double rate = sc.nextDouble();
        System.out.print("Enter Time: ");
        double time = sc.nextDouble();
        double si = (principal * rate * time) / 100;
        System.out.println("Simple Interest = " + si + "\n");

        // 2. Perimeter of Rectangle
        System.out.println("7. Perimeter of Rectangle");
        System.out.print("Enter length: ");
        double length = sc.nextDouble();
        System.out.print("Enter width: ");
        double width = sc.nextDouble();
        double perimeter = 2 * (length + width);
        System.out.println("Perimeter = " + perimeter + "\n");

        // 3. Power Calculation
        System.out.println("8. Power Calculation");
        System.out.print("Enter base: ");
        double base = sc.nextDouble();
        System.out.print("Enter exponent: ");
        double exp = sc.nextDouble();
        double power = Math.pow(base, exp);
        System.out.println("Result = " + power + "\n");

        // 4. Average of Three Numbers
        System.out.println("9. Average of Three Numbers");
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.print("Enter third number: ");
        double c = sc.nextDouble();
        double avg = (a + b + c) / 3;
        System.out.println("Average = " + avg + "\n");

        // 5. Kilometers to Miles
        System.out.println("10. Kilometers to Miles");
        System.out.print("Enter distance in kilometers: ");
        double km = sc.nextDouble();
        double miles = km * 0.621371;
        System.out.println("Miles = " + miles);

        sc.close();
    }
}