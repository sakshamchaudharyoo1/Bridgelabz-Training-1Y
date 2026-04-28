import java.util.*;

// ================= MAIN CLASS =================
public class GenericsPrograms {
    public static void main(String[] args) {

        // 1. Generic Box
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println("Integer Box: " + intBox.get());

        Box<String> strBox = new Box<>();
        strBox.set("Hello");
        System.out.println("String Box: " + strBox.get());

        Box<Double> doubleBox = new Box<>();
        doubleBox.set(25.5);
        System.out.println("Double Box: " + doubleBox.get());

        // 2. Generic Pair
        Pair<String, Integer> student = new Pair<>("Amol", 20);
        System.out.println("Pair: " + student.getFirst() + ", " + student.getSecond());

        // 3. Compare Two Values
        System.out.println("Equal? " + isEqual("Java", "Java"));

        // 4. Maximum of Three
        System.out.println("Maximum: " + maximum(10, 25, 15));

        // 5. Fruit Storage
        FruitBox<Fruit> fruitBox = new FruitBox<>();
        fruitBox.add(new Apple());
        fruitBox.add(new Mango());
        fruitBox.display();

        // 6. Numeric Sum
        List<Integer> intList = Arrays.asList(10, 20, 30);
        List<Double> doubleList = Arrays.asList(5.5, 4.5);

        System.out.println("Sum Integer List: " + sumNumbers(intList));
        System.out.println("Sum Double List: " + sumNumbers(doubleList));

        // 7. Copy List Elements
        List<Number> dest = new ArrayList<>();
        copyList(dest, intList);
        System.out.println("Copied List: " + dest);

        // 8. Animal Hierarchy
        List<Dog> dogs = Arrays.asList(new Dog(), new Dog());
        printAnimals(dogs);

        // 9. Generic Cart
        Cart<String> electronicsCart = new Cart<>();
        electronicsCart.addItem("Mobile");
        electronicsCart.addItem("Laptop");
        electronicsCart.displayItems();

        // 10. Price Calculator
        List<Product> items = new ArrayList<>();
        items.add(new Mobile(20000));
        items.add(new Laptop(50000));

        System.out.println("Total Price: " + calculateTotal(items));

        // 11. Fleet Manager
        FleetManager<Truck> truckFleet = new FleetManager<>();
        truckFleet.addVehicle(new Truck("Truck 1"));
        truckFleet.showFleet();

        // 12. Warehouse
        Storage<Electronics> storage = new Storage<>();
        storage.addItem(new Electronics("TV"));
        storage.showItems();

        // 13. Marketplace
        ProductCatalog<BookCategory> book = new ProductCatalog<>("Java Book", 500);
        applyDiscount(book, 10);

        // 14. Course Management
        Course<ExamCourse> exam = new Course<>(new ExamCourse());
        exam.showCourse();

        // 15. Meal Plan
        Meal<VegetarianMeal> meal = new Meal<>(new VegetarianMeal());
        meal.generate();

        // 16. Resume Screening
        Resume<SoftwareEngineer> resume = new Resume<>(new SoftwareEngineer());
        resume.process();
    }

    // Generic Method Compare
    public static <T> boolean isEqual(T a, T b) {
        return a.equals(b);
    }

    // Generic Maximum
    public static <T extends Comparable<T>> T maximum(T x, T y, T z) {
        T max = x;
        if (y.compareTo(max) > 0) max = y;
        if (z.compareTo(max) > 0) max = z;
        return max;
    }

    // Sum Numbers
    public static double sumNumbers(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list)
            sum += n.doubleValue();
        return sum;
    }

    // Copy List
    public static void copyList(List<? super Number> dest, List<? extends Number> src) {
        dest.addAll(src);
    }

    // Print Animals
    public static void printAnimals(List<? extends Animal> animals) {
        for (Animal a : animals)
            System.out.println(a);
    }

    // Calculate Total
    public static double calculateTotal(List<? extends Product> items) {
        double total = 0;
        for (Product p : items)
            total += p.getPrice();
        return total;
    }

    // Apply Discount
    public static <T extends ProductCatalog<?>> void applyDiscount(T product, double percent) {
        double discount = product.price * percent / 100;
        product.price -= discount;
        System.out.println("After Discount: " + product.price);
    }
}

// ================= 1 Box =================
class Box<T> {
    private T value;
    public void set(T value) { this.value = value; }
    public T get() { return value; }
}

// ================= 2 Pair =================
class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() { return first; }
    public U getSecond() { return second; }
}

// ================= 5 Fruit =================
class Fruit {}
class Apple extends Fruit {
    public String toString() { return "Apple"; }
}
class Mango extends Fruit {
    public String toString() { return "Mango"; }
}

class FruitBox<T extends Fruit> {
    List<T> fruits = new ArrayList<>();

    void add(T fruit) { fruits.add(fruit); }

    void display() {
        System.out.println("Fruits: " + fruits);
    }
}

// ================= 8 Animal =================
class Animal {}
class Dog extends Animal {
    public String toString() { return "Dog"; }
}
class Cat extends Animal {
    public String toString() { return "Cat"; }
}

// ================= 9 Cart =================
class Cart<T> {
    List<T> items = new ArrayList<>();

    void addItem(T item) { items.add(item); }

    void removeItem(T item) { items.remove(item); }

    void displayItems() {
        System.out.println("Cart Items: " + items);
    }
}

// ================= 10 Product =================
class Product {
    double price;
    Product(double price) { this.price = price; }
    double getPrice() { return price; }
}

class Mobile extends Product {
    Mobile(double price) { super(price); }
}

class Laptop extends Product {
    Laptop(double price) { super(price); }
}

// ================= 11 Fleet =================
class Vehicle {
    String name;
    Vehicle(String name) { this.name = name; }

    public String toString() { return name; }
}

class Truck extends Vehicle {
    Truck(String name) { super(name); }
}

class Bike extends Vehicle {
    Bike(String name) { super(name); }
}

class FleetManager<T extends Vehicle> {
    List<T> fleet = new ArrayList<>();

    void addVehicle(T v) { fleet.add(v); }

    void showFleet() {
        System.out.println("Fleet: " + fleet);
    }
}

// ================= 12 Warehouse =================
abstract class WarehouseItem {
    String name;
    WarehouseItem(String name) { this.name = name; }

    public String toString() { return name; }
}

class Electronics extends WarehouseItem {
    Electronics(String name) { super(name); }
}

class Groceries extends WarehouseItem {
    Groceries(String name) { super(name); }
}

class Furniture extends WarehouseItem {
    Furniture(String name) { super(name); }
}

class Storage<T extends WarehouseItem> {
    List<T> items = new ArrayList<>();

    void addItem(T item) { items.add(item); }

    void showItems() {
        System.out.println("Storage: " + items);
    }
}

// ================= 13 Marketplace =================
class BookCategory {}
class ClothingCategory {}

class ProductCatalog<T> {
    String name;
    double price;

    ProductCatalog(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// ================= 14 Course =================
abstract class CourseType {}
class ExamCourse extends CourseType {}
class AssignmentCourse extends CourseType {}

class Course<T extends CourseType> {
    T type;

    Course(T type) { this.type = type; }

    void showCourse() {
        System.out.println("Course Type: " + type.getClass().getSimpleName());
    }
}

// ================= 15 Meal =================
interface MealPlan {}
class VegetarianMeal implements MealPlan {}
class VeganMeal implements MealPlan {}

class Meal<T extends MealPlan> {
    T plan;

    Meal(T plan) { this.plan = plan; }

    void generate() {
        System.out.println("Meal Plan: " + plan.getClass().getSimpleName());
    }
}

// ================= 16 Resume =================
abstract class JobRole {}
class SoftwareEngineer extends JobRole {}
class DataScientist extends JobRole {}

class Resume<T extends JobRole> {
    T role;

    Resume(T role) { this.role = role; }

    void process() {
        System.out.println("Processing Resume for: " + role.getClass().getSimpleName());
    }
}