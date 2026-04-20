// Functional Interfaces Example
// Save as Main.java

import java.util.function.Predicate;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {

        // 1. Temperature Alert System using Predicate<Double>
        Predicate<Double> tempAlert = temp -> temp > 40.0;

        double temperature = 42.5;
        if (tempAlert.test(temperature)) {
            System.out.println("Alert! Temperature crossed threshold: " + temperature);
        } else {
            System.out.println("Temperature is normal: " + temperature);
        }

        System.out.println();

        // 2. String Length Checker using Function<String, Integer>
        Function<String, Integer> stringLength = msg -> msg.length();

        String message = "Welcome to Java Functional Interfaces";
        int length = stringLength.apply(message);

        System.out.println("Message: " + message);
        System.out.println("Length: " + length);

        if (length > 20) {
            System.out.println("Message exceeds character limit.");
        } else {
            System.out.println("Message within limit.");
        }

        System.out.println();

        // 3. Background Job Execution using Runnable
        Runnable backgroundTask = () -> {
            System.out.println("Background task started...");
            for (int i = 1; i <= 5; i++) {
                System.out.println("Processing step " + i);
            }
            System.out.println("Background task completed.");
        };

        Thread thread = new Thread(backgroundTask);
        thread.start();
    }
}