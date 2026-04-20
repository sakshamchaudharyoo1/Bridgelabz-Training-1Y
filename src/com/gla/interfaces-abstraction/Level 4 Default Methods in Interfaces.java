// Default Methods in Interfaces
// Save as Main.java

// 1. Payment Gateway Integration
interface PaymentProcessor {
    void pay(double amount);

    default void refund(double amount) {
        System.out.println("Refund of ₹" + amount + " processed successfully.");
    }
}

class Paytm implements PaymentProcessor {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Paytm");
    }
}

class PhonePe implements PaymentProcessor {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using PhonePe");
    }
}

// 2. Data Export Feature
interface Exportable {
    void export();

    default void exportToJSON() {
        System.out.println("Exporting data to JSON format...");
    }
}

class CSVReport implements Exportable {
    public void export() {
        System.out.println("Exporting report to CSV format...");
    }
}

class PDFReport implements Exportable {
    public void export() {
        System.out.println("Exporting report to PDF format...");
    }
}

// 3. Smart Vehicle Dashboard
interface VehicleDashboard {
    void displaySpeed();

    default void displayBattery() {
        System.out.println("Battery feature not available.");
    }
}

class Car implements VehicleDashboard {
    public void displaySpeed() {
        System.out.println("Car Speed: 80 km/h");
    }
}

class ElectricCar implements VehicleDashboard {
    public void displaySpeed() {
        System.out.println("Electric Car Speed: 65 km/h");
    }

    public void displayBattery() {
        System.out.println("Battery: 78%");
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        // Payment Gateway
        PaymentProcessor p1 = new Paytm();
        PaymentProcessor p2 = new PhonePe();

        p1.pay(500);
        p1.refund(200);

        p2.pay(1000);
        p2.refund(300);

        System.out.println();

        // Data Export
        Exportable r1 = new CSVReport();
        Exportable r2 = new PDFReport();

        r1.export();
        r1.exportToJSON();

        r2.export();
        r2.exportToJSON();

        System.out.println();

        // Vehicle Dashboard
        VehicleDashboard v1 = new Car();
        VehicleDashboard v2 = new ElectricCar();

        v1.displaySpeed();
        v1.displayBattery();

        v2.displaySpeed();
        v2.displayBattery();
    }
}