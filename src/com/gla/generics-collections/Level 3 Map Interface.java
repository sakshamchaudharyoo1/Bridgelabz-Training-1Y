import java.util.*;

public class MapPrograms {

    public static void main(String[] args) {

        // 1. Word Frequency Counter
        String text = "Hello world, hello Java!";
        System.out.println("Word Frequency: " + wordFrequency(text));

        // 2. Invert Map
        Map<String, Integer> original = new HashMap<>();
        original.put("A", 1);
        original.put("B", 2);
        original.put("C", 1);
        System.out.println("Inverted Map: " + invertMap(original));

        // 3. Highest Value Key
        Map<String, Integer> marks = new HashMap<>();
        marks.put("A", 10);
        marks.put("B", 20);
        marks.put("C", 15);
        System.out.println("Highest Value Key: " + maxKey(marks));

        // 4. Merge Two Maps
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("A", 1);
        map1.put("B", 2);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("B", 3);
        map2.put("C", 4);

        System.out.println("Merged Map: " + mergeMaps(map1, map2));

        // 5. Group Employees by Department
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "HR"),
                new Employee("Bob", "IT"),
                new Employee("Carol", "HR")
        );

        System.out.println("Grouped Employees: " + groupByDepartment(employees));

        // Student Grade Tracker
        studentGradeTracker();

        // Inventory Management
        inventorySystem();

        // Voting Count
        votingSystem();

        // Library Catalog
        libraryCatalog();

        // Country Capital Lookup
        countryCapital();

        // Employee Salary Directory
        salaryDirectory();

        // Website Visit Tracker
        websiteTracker();

    }

    // ================= BASIC MAP QUESTIONS =================

    static Map<String, Integer> wordFrequency(String text) {
        Map<String, Integer> map = new HashMap<>();

        text = text.toLowerCase().replaceAll("[^a-zA-Z ]", "");
        String[] words = text.split("\\s+");

        for (String word : words)
            map.put(word, map.getOrDefault(word, 0) + 1);

        return map;
    }

    static <K, V> Map<V, List<K>> invertMap(Map<K, V> map) {
        Map<V, List<K>> result = new HashMap<>();

        for (Map.Entry<K, V> entry : map.entrySet()) {
            result.putIfAbsent(entry.getValue(), new ArrayList<>());
            result.get(entry.getValue()).add(entry.getKey());
        }

        return result;
    }

    static String maxKey(Map<String, Integer> map) {
        String maxKey = null;
        int max = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> e : map.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                maxKey = e.getKey();
            }
        }
        return maxKey;
    }

    static Map<String, Integer> mergeMaps(Map<String, Integer> m1, Map<String, Integer> m2) {
        Map<String, Integer> result = new HashMap<>(m1);

        for (Map.Entry<String, Integer> e : m2.entrySet()) {
            result.put(e.getKey(), result.getOrDefault(e.getKey(), 0) + e.getValue());
        }

        return result;
    }

    static Map<String, List<String>> groupByDepartment(List<Employee> list) {
        Map<String, List<String>> map = new HashMap<>();

        for (Employee e : list) {
            map.putIfAbsent(e.department, new ArrayList<>());
            map.get(e.department).add(e.name);
        }

        return map;
    }

    // ================= PROJECTS =================

    static void studentGradeTracker() {
        System.out.println("\nStudent Grade Tracker");

        TreeMap<String, Double> grades = new TreeMap<>();

        grades.put("Aman", 75.0);
        grades.put("Riya", 88.5);
        grades.put("Karan", 69.0);

        grades.put("Aman", 82.0); // update
        grades.remove("Karan");

        for (Map.Entry<String, Double> e : grades.entrySet())
            System.out.println(e.getKey() + " = " + e.getValue());
    }

    static void inventorySystem() {
        System.out.println("\nInventory Management");

        Map<String, Integer> stock = new HashMap<>();

        stock.put("Rice", 10);
        stock.put("Milk", 5);

        stock.put("Rice", stock.get("Rice") - 10); // sold

        stock.put("Milk", stock.get("Milk") + 20); // shipment

        for (String item : stock.keySet()) {
            if (stock.get(item) <= 0)
                System.out.println(item + " Out of Stock");
        }
    }

    static void votingSystem() {
        System.out.println("\nVoting System");

        Map<String, Integer> votes = new HashMap<>();

        String[] voteList = {"A", "B", "A", "C", "B", "A", "C", "A", "B", "A"};

        for (String v : voteList)
            votes.put(v, votes.getOrDefault(v, 0) + 1);

        System.out.println(votes);
        System.out.println("Winner: " + maxKey(votes));
    }

    static void libraryCatalog() {
        System.out.println("\nLibrary Catalog");

        TreeMap<String, String> books = new TreeMap<>();

        books.put("978-111", "Java");
        books.put("978-222", "Python");
        books.put("978-333", "C++");

        System.out.println("Search ISBN 978-222: " + books.get("978-222"));

        books.remove("978-333");

        for (Map.Entry<String, String> e : books.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());
    }

    static void countryCapital() {
        System.out.println("\nCountry Capitals");

        TreeMap<String, String> map = new TreeMap<>();

        map.put("India", "New Delhi");
        map.put("USA", "Washington");
        map.put("Japan", "Tokyo");
        map.put("France", "Paris");

        System.out.println("Capital of India: " + map.get("India"));

        for (Map.Entry<String, String> e : map.entrySet())
            System.out.println(e.getKey() + " = " + e.getValue());
    }

    static void salaryDirectory() {
        System.out.println("\nEmployee Salary");

        Map<String, Double> salary = new HashMap<>();

        salary.put("A", 40000.0);
        salary.put("B", 50000.0);
        salary.put("C", 60000.0);

        salary.put("A", salary.get("A") * 1.10);

        double total = 0;
        for (double s : salary.values())
            total += s;

        System.out.println("Average Salary: " + total / salary.size());

        double max = Collections.max(salary.values());

        for (String name : salary.keySet()) {
            if (salary.get(name) == max)
                System.out.println("Highest Paid: " + name);
        }
    }

    static void websiteTracker() {
        System.out.println("\nWebsite Visit Tracker");

        Map<String, Integer> visits = new HashMap<>();

        String[] pages = {"home", "about", "products", "home", "products", "contact", "home"};

        for (String page : pages)
            visits.put(page, visits.getOrDefault(page, 0) + 1);

        List<Map.Entry<String, Integer>> list = new ArrayList<>(visits.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        for (Map.Entry<String, Integer> e : list)
            System.out.println(e.getKey() + " = " + e.getValue());

        System.out.println("Most Visited: " + list.get(0).getKey());
    }
}

// ================= SUPPORT CLASS =================

class Employee {
    String name;
    String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
}