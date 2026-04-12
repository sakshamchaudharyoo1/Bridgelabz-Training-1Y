// Abstract class Patient
abstract class Patient {
    private String patientId;
    private String name;
    private int age;

    // Encapsulated sensitive data
    private String diagnosis;
    private String medicalHistory;

    public Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    // Abstract method
    public abstract double calculateBill();

    // Concrete method
    public String getPatientDetails() {
        return "ID: " + patientId + ", Name: " + name + ", Age: " + age;
    }

    // Encapsulation: getters and setters for sensitive data
    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
}

// Interface for Medical Records
interface MedicalRecord {
    void addRecord(String record);
    void viewRecords();
}

// InPatient subclass
class InPatient extends Patient implements MedicalRecord {
    private int daysAdmitted;
    private double dailyRate;
    private java.util.List<String> records = new java.util.ArrayList<>();

    public InPatient(String patientId, String name, int age, int daysAdmitted, double dailyRate) {
        super(patientId, name, age);
        this.daysAdmitted = daysAdmitted;
        this.dailyRate = dailyRate;
    }

    @Override
    public double calculateBill() {
        return daysAdmitted * dailyRate;
    }

    @Override
    public void addRecord(String record) {
        records.add(record);
    }

    @Override
    public void viewRecords() {
        System.out.println("Medical Records for InPatient:");
        for (String r : records) {
            System.out.println("- " + r);
        }
    }
}

// OutPatient subclass
class OutPatient extends Patient implements MedicalRecord {
    private double consultationFee;
    private java.util.List<String> records = new java.util.ArrayList<>();

    public OutPatient(String patientId, String name, int age, double consultationFee) {
        super(patientId, name, age);
        this.consultationFee = consultationFee;
    }

    @Override
    public double calculateBill() {
        return consultationFee;
    }

    @Override
    public void addRecord(String record) {
        records.add(record);
    }

    @Override
    public void viewRecords() {
        System.out.println("Medical Records for OutPatient:");
        for (String r : records) {
            System.out.println("- " + r);
        }
    }
}

// Demonstration of polymorphism
public class HospitalManagement {
    public static void main(String[] args) {
        Patient p1 = new InPatient("P001", "Alice", 30, 5, 2000);
        Patient p2 = new OutPatient("P002", "Bob", 40, 500);

        System.out.println(p1.getPatientDetails());
        System.out.println("Bill: " + p1.calculateBill());

        System.out.println(p2.getPatientDetails());
        System.out.println("Bill: " + p2.calculateBill());

        // Using interface methods
        ((InPatient) p1).addRecord("Surgery performed");
        ((InPatient) p1).viewRecords();

        ((OutPatient) p2).addRecord("Consultation for fever");
        ((OutPatient) p2).viewRecords();
    }
}