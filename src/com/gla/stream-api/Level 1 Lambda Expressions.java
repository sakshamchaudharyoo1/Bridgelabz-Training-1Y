import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        // ================= Lambda Expressions =================

        // 1. Smart Home Lighting Automation
        System.out.println("1. Smart Home Lighting Automation");

        Runnable motion = () -> System.out.println("Motion detected: Lights ON");
        Runnable night = () -> System.out.println("Night mode: Dim Lights ON");
        Runnable voice = () -> System.out.println("Voice command: Color Lights ON");

        motion.run();
        night.run();
        voice.run();


        // 2. Custom Sorting in E-Commerce
        System.out.println("\n2. Custom Sorting in E-Commerce");

        List<Product> list = new ArrayList<>();
        list.add(new Product("Laptop", 50000, 4.5, 10));
        list.add(new Product("Phone", 30000, 4.8, 20));
        list.add(new Product("Tablet", 20000, 4.2, 15));

        // Sort by Price
        list.sort((a, b) -> a.price - b.price);
        System.out.println("Sort by Price:");
        list.forEach(System.out::println);

        // Sort by Rating
        list.sort((a, b) -> Double.compare(b.rating, a.rating));
        System.out.println("Sort by Rating:");
        list.forEach(System.out::println);


        // 3. Notification Filtering
        System.out.println("\n3. Notification Filtering");

        List<String> alerts = Arrays.asList(
                "Emergency Alert",
                "General Reminder",
                "Critical Alert"
        );

        Predicate<String> filter = s -> s.contains("Alert");

        alerts.stream()
              .filter(filter)
              .forEach(System.out::println);


        // ================= Method References =================

        // 1. Hospital Patient ID Printing
        System.out.println("\n4. Hospital Patient ID Printing");

        List<String> ids = Arrays.asList("P101", "P102", "P103");
        ids.forEach(System.out::println);


        // 2. Name Uppercasing
        System.out.println("\n5. Name Uppercasing");

        List<String> names = Arrays.asList("saksham", "rahul", "amit");

        names.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);


        // 3. Invoice Object Creation
        System.out.println("\n6. Invoice Object Creation");

        List<String> txns = Arrays.asList("T001", "T002", "T003");

        txns.stream()
            .map(Invoice::new)
            .forEach(System.out::println);
    }
}

class Product {
    String name;
    int price;
    double rating;
    int discount;

    Product(String name, int price, double rating, int discount) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.discount = discount;
    }

    public String toString() {
        return name + " " + price + " " + rating;
    }
}

class Invoice {
    String id;

    Invoice(String id) {
        this.id = id;
    }

    public String toString() {
        return "Invoice: " + id;
    }
}