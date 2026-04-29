import java.util.*;
import java.util.stream.*;
import java.time.*;

public class Main {
    public static void main(String[] args) {

        // ================= STREAM API =================

        // 1. Top 5 Trending Movies
        System.out.println("1. Top 5 Trending Movies");

        List<Movie> movies = Arrays.asList(
                new Movie("A", 4.8, 2024),
                new Movie("B", 4.5, 2023),
                new Movie("C", 4.9, 2025),
                new Movie("D", 4.2, 2022),
                new Movie("E", 4.7, 2024),
                new Movie("F", 4.6, 2025)
        );

        movies.stream()
                .filter(m -> m.rating >= 4.5)
                .sorted((a, b) -> Double.compare(b.rating, a.rating))
                .limit(5)
                .forEach(System.out::println);


        // 2. Hospital Doctor Availability
        System.out.println("\n2. Hospital Doctor Availability");

        List<Doctor> doctors = Arrays.asList(
                new Doctor("Ravi", "Cardio", true),
                new Doctor("Amit", "Dentist", false),
                new Doctor("Neha", "Neurology", true)
        );

        doctors.stream()
                .filter(d -> d.weekend)
                .sorted((a, b) -> a.speciality.compareTo(b.speciality))
                .forEach(System.out::println);


        // 3. Insurance Claim Analysis
        System.out.println("\n3. Insurance Claim Analysis");

        List<Claim> claims = Arrays.asList(
                new Claim("Health", 5000),
                new Claim("Health", 7000),
                new Claim("Car", 10000),
                new Claim("Car", 8000)
        );

        Map<String, Double> avg = claims.stream()
                .collect(Collectors.groupingBy(
                        c -> c.type,
                        Collectors.averagingDouble(c -> c.amount)
                ));

        System.out.println(avg);


        // 4. Filtering Expiring Memberships
        System.out.println("\n4. Expiring Memberships");

        List<Member> members = Arrays.asList(
                new Member("Rahul", LocalDate.now().plusDays(10)),
                new Member("Amit", LocalDate.now().plusDays(40)),
                new Member("Neha", LocalDate.now().plusDays(20))
        );

        members.stream()
                .filter(m -> m.expiry.isBefore(LocalDate.now().plusDays(30)))
                .forEach(System.out::println);


        // 5. Transforming Names for Display
        System.out.println("\n5. Names in Uppercase");

        List<String> names = Arrays.asList("saksham", "rahul", "amit");

        names.stream()
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);



        // ================= forEach() METHOD =================

        // 1. Stock Price Logger
        System.out.println("\n6. Stock Price Logger");

        List<Double> prices = Arrays.asList(101.5, 102.8, 99.9);
        prices.forEach(p -> System.out.println("Price: " + p));


        // 2. Event Attendee Welcome Message
        System.out.println("\n7. Welcome Messages");

        List<String> attendees = Arrays.asList("Rahul", "Neha", "Amit");
        attendees.forEach(name ->
                System.out.println("Welcome " + name)
        );


        // 3. IoT Sensor Readings
        System.out.println("\n8. Sensor Readings");

        List<Integer> readings = Arrays.asList(45, 80, 60, 90);

        readings.stream()
                .filter(r -> r > 70)
                .forEach(System.out::println);


        // 4. Email Notifications
        System.out.println("\n9. Email Notifications");

        List<String> emails = Arrays.asList("a@gmail.com", "b@gmail.com");

        emails.forEach(email ->
                System.out.println("Mail sent to " + email)
        );


        // 5. Logging Transactions
        System.out.println("\n10. Transaction Logs");

        List<String> ids = Arrays.asList("T101", "T102");

        ids.forEach(id ->
                System.out.println(LocalDateTime.now()
                        + " - Transaction: " + id)
        );
    }
}


// Classes

class Movie {
    String name;
    double rating;
    int year;

    Movie(String name, double rating, int year) {
        this.name = name;
        this.rating = rating;
        this.year = year;
    }

    public String toString() {
        return name + " " + rating + " " + year;
    }
}

class Doctor {
    String name, speciality;
    boolean weekend;

    Doctor(String name, String speciality, boolean weekend) {
        this.name = name;
        this.speciality = speciality;
        this.weekend = weekend;
    }

    public String toString() {
        return name + " " + speciality;
    }
}

class Claim {
    String type;
    double amount;

    Claim(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }
}

class Member {
    String name;
    LocalDate expiry;

    Member(String name, LocalDate expiry) {
        this.name = name;
        this.expiry = expiry;
    }

    public String toString() {
        return name + " expires on " + expiry;
    }
}