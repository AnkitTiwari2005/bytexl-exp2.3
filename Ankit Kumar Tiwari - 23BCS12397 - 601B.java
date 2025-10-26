// Ankit Kumar Tiwari - 23BCS12397
import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name; this.age = age; this.salary = salary;
    }
}

class Student {
    String name;
    double percentage;

    Student(String name, double percentage) {
        this.name = name; this.percentage = percentage;
    }
}

class Product {
    String name, category;
    double price;

    Product(String name, String category, double price) {
        this.name = name; this.category = category; this.price = price;
    }
}

public class StreamLambdaApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = Arrays.asList(
            new Employee("Rahul", 25, 45000),
            new Employee("Ankit", 22, 35000),
            new Employee("Sneha", 28, 55000),
            new Employee("Riya", 24, 40000)
        );

        List<Student> students = Arrays.asList(
            new Student("Aman", 85),
            new Student("Priya", 72),
            new Student("Karan", 91),
            new Student("Mehak", 78)
        );

        List<Product> products = Arrays.asList(
            new Product("Laptop", "Electronics", 60000),
            new Product("Phone", "Electronics", 35000),
            new Product("Shirt", "Clothing", 1200),
            new Product("Jeans", "Clothing", 1800),
            new Product("Mixer", "Home", 3000),
            new Product("Sofa", "Home", 25000)
        );

        int choice;
        do {
            System.out.println("\n===== STREAM & LAMBDA MENU =====");
            System.out.println("1. Sort Employees by Salary");
            System.out.println("2. Filter Students >75% and Sort by Marks");
            System.out.println("3. Process Products Dataset");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    employees.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));
                    System.out.println("\nEmployees Sorted by Salary:");
                    employees.forEach(e -> System.out.println(e.name + " - " + e.salary));
                    break;

                case 2:
                    System.out.println("\nStudents with >75% sorted by marks:");
                    students.stream()
                            .filter(s -> s.percentage > 75)
                            .sorted(Comparator.comparingDouble(s -> s.percentage))
                            .forEach(s -> System.out.println(s.name + " - " + s.percentage));
                    break;

                case 3:
                    System.out.println("\nMost Expensive Product in Each Category:");
                    products.stream()
                            .collect(Collectors.groupingBy(
                                    p -> p.category,
                                    Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                            ))
                            .forEach((cat, prod) -> 
                                System.out.println(cat + " -> " + prod.get().name + " : " + prod.get().price));

                    double avgPrice = products.stream()
                            .collect(Collectors.averagingDouble(p -> p.price));
                    System.out.println("Average Price of All Products: " + avgPrice);
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
    }
}
