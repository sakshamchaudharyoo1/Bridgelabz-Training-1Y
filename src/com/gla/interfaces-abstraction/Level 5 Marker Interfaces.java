// Marker Interfaces Example
// Save as Main.java

// 1. Data Serialization for Backup
interface BackupSerializable {
    // Marker Interface
}

class EmployeeData implements BackupSerializable {
    String name = "Saksham";
    int id = 101;
}

class BackupProcessor {
    static void processBackup(Object obj) {
        if (obj instanceof BackupSerializable) {
            System.out.println("Object is eligible for backup.");
        } else {
            System.out.println("Object is NOT eligible for backup.");
        }
    }
}

// 2. Cloning Prototype Objects
class Product implements Cloneable {
    String productName = "Laptop";
    double price = 55000;

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

// 3. Sensitive Data Tagging
interface SensitiveData {
    // Marker Interface
}

class BankDetails implements SensitiveData {
    String accountNumber = "1234567890";
    String ifsc = "SBIN0001234";
}

class SecurityProcessor {
    static void checkSecurity(Object obj) {
        if (obj instanceof SensitiveData) {
            System.out.println("Sensitive Data Detected. Apply Encryption.");
        } else {
            System.out.println("Normal Data.");
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        // 1. Backup Processing
        EmployeeData emp = new EmployeeData();
        BackupProcessor.processBackup(emp);

        System.out.println();

        // 2. Cloneable Example
        try {
            Product p1 = new Product();
            Product p2 = (Product) p1.clone();

            System.out.println("Original Product: " + p1.productName + " - ₹" + p1.price);
            System.out.println("Cloned Product: " + p2.productName + " - ₹" + p2.price);

        } catch (CloneNotSupportedException e) {
            System.out.println("Cloning not supported.");
        }

        System.out.println();

        // 3. Sensitive Data Check
        BankDetails bank = new BankDetails();
        SecurityProcessor.checkSecurity(bank);
    }
}