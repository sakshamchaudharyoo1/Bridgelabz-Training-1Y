// Static Methods in Interfaces
// Save as Main.java

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// 1. Password Strength Validator
interface SecurityUtils {

    static boolean isStrongPassword(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[a-z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[@#$%^&+=!].*");
    }
}

// 2. Unit Conversion Tool
interface UnitConverter {

    static double kmToMiles(double km) {
        return km * 0.621371;
    }

    static double kgToLbs(double kg) {
        return kg * 2.20462;
    }
}

// 3. Date Format Utility
interface DateUtils {

    static String formatDate(LocalDate date, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return date.format(formatter);
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        // Password Strength Validator
        String password = "Secure@123";

        if (SecurityUtils.isStrongPassword(password)) {
            System.out.println("Strong Password");
        } else {
            System.out.println("Weak Password");
        }

        System.out.println();

        // Unit Conversion Tool
        double km = 10;
        double kg = 5;

        System.out.println(km + " km = " + UnitConverter.kmToMiles(km) + " miles");
        System.out.println(kg + " kg = " + UnitConverter.kgToLbs(kg) + " lbs");

        System.out.println();

        // Date Format Utility
        LocalDate today = LocalDate.now();

        System.out.println("DD/MM/YYYY : " +
                DateUtils.formatDate(today, "dd/MM/yyyy"));

        System.out.println("MM-dd-yyyy : " +
                DateUtils.formatDate(today, "MM-dd-yyyy"));

        System.out.println("dd MMM yyyy : " +
                DateUtils.formatDate(today, "dd MMM yyyy"));
    }
}