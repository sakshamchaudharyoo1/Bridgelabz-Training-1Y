// Interface
interface Insurable {
    double calculateInsurance(int days);
    String getInsuranceDetails();
}

// Abstract Class
abstract class Vehicle {
    private String vehicleNumber;
    private String type;
    private double rentalRate;

    // Constructor
    public Vehicle(String vehicleNumber, String type, double rentalRate) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.rentalRate = rentalRate;
    }

    // Encapsulation (Getters & Setters)
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getRentalRate() {
        return rentalRate;
    }

    public void setRentalRate(double rentalRate) {
        this.rentalRate = rentalRate;
    }

    // Abstract method
    abstract double calculateRentalCost(int days);

    // Common method
    public void displayDetails() {
        System.out.println("Vehicle No: " + vehicleNumber);
        System.out.println("Type: " + type);
        System.out.println("Rate per day: " + rentalRate);
    }
}

// Car Class
class Car extends Vehicle implements Insurable {
    private String insurancePolicyNumber; // sensitive data

    public Car(String number, double rate, String policy) {
        super(number, "Car", rate);
        this.insurancePolicyNumber = policy;
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    @Override
    public double calculateInsurance(int days) {
        return 200 * days;
    }

    @Override
    public String getInsuranceDetails() {
        return "Car Insurance (Policy hidden)";
    }
}

// Bike Class
class Bike extends Vehicle implements Insurable {
    private String insurancePolicyNumber;

    public Bike(String number, double rate, String policy) {
        super(number, "Bike", rate);
        this.insurancePolicyNumber = policy;
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    @Override
    public double calculateInsurance(int days) {
        return 50 * days;
    }

    @Override
    public String getInsuranceDetails() {
        return "Bike Insurance (Policy hidden)";
    }
}

// Truck Class
class Truck extends Vehicle implements Insurable {
    private String insurancePolicyNumber;

    public Truck(String number, double rate, String policy) {
        super(number, "Truck", rate);
        this.insurancePolicyNumber = policy;
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalRate() * days + 500; // extra fixed charge
    }

    @Override
    public double calculateInsurance(int days) {
        return 300 * days;
    }

    @Override
    public String getInsuranceDetails() {
        return "Truck Insurance (Policy hidden)";
    }
}

// Main Class
public class VehicleRentalSystem {
    public static void main(String[] args) {

        Vehicle v1 = new Car("UP32AB1234", 2000, "CAR123");
        Vehicle v2 = new Bike("UP32XY5678", 500, "BIKE456");
        Vehicle v3 = new Truck("UP32TR9999", 4000, "TRUCK789");

        Vehicle[] vehicles = {v1, v2, v3};

        int days = 5;

        for (Vehicle v : vehicles) {
            v.displayDetails();
            System.out.println("Rental Cost: " + v.calculateRentalCost(days));

            if (v instanceof Insurable) {
                Insurable ins = (Insurable) v;
                System.out.println("Insurance Cost: " + ins.calculateInsurance(days));
                System.out.println(ins.getInsuranceDetails());
            }

            System.out.println("---------------------------");
        }
    }
}
