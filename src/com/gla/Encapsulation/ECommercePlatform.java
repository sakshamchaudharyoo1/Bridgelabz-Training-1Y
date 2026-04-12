// Interface
interface Taxable {
    double calculateTax();
    String getTaxDetails();
}

// Abstract Class
abstract class Product {
    private int productId;
    private String name;
    private double price;

    // Constructor
    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Getters and Setters (Encapsulation)
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Abstract Method
    abstract double calculateDiscount();

    // Common method
    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}

// Electronics Class
class Electronics extends Product implements Taxable {
    private static final double TAX_RATE = 0.18;

    public Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.10;
    }

    @Override
    public double calculateTax() {
        return getPrice() * TAX_RATE;
    }

    @Override
    public String getTaxDetails() {
        return "Electronics Tax: 18%";
    }
}

// Clothing Class
class Clothing extends Product implements Taxable {
    private static final double TAX_RATE = 0.05;

    public Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.20;
    }

    @Override
    public double calculateTax() {
        return getPrice() * TAX_RATE;
    }

    @Override
    public String getTaxDetails() {
        return "Clothing Tax: 5%";
    }
}

// Groceries Class
class Groceries extends Product {

    public Groceries(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.05;
    }
}

// Main Class
public class ECommercePlatform {
    public static void main(String[] args) {

        Product p1 = new Electronics(1, "Laptop", 50000);
        Product p2 = new Clothing(2, "T-Shirt", 1000);
        Product p3 = new Groceries(3, "Rice", 2000);

        Product[] products = {p1, p2, p3};

        for (Product p : products) {
            p.displayProduct();
            System.out.println("Discount: " + p.calculateDiscount());

            if (p instanceof Taxable) {
                Taxable t = (Taxable) p;
                System.out.println("Tax: " + t.calculateTax());
                System.out.println(t.getTaxDetails());
            } else {
                System.out.println("No Tax Applicable");
            }

            System.out.println("---------------------------");
        }
    }
}
