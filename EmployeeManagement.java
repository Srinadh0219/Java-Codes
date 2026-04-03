import java.util.*;

// Employee class (Blueprint)
class Employee {
    private String name;
    private String address;
    private double salary;

    // Constructor

    public Employee(String name, String address, double salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
    }

    // Getters
    
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Address: " + address + ", Salary: " + salary;
    }
}

// Database class
class EmployeeDatabase {
    private List<Employee> employees; // Store all employees

    public EmployeeDatabase() {
        employees = new ArrayList<>();
    }

    // Add employee in sorted order (grouping by first character)
    public void addEmployee(Employee emp) {
        if (employees.isEmpty()) {
            employees.add(emp);
            return;
        }

        char firstChar = Character.toUpperCase(emp.getName().charAt(0));

        // Insert employee in the correct position so that grouping is maintained
        int i = 0;
        while (i < employees.size() && Character.toUpperCase(employees.get(i).getName().charAt(0)) <= firstChar) {
            i++;
        }
        employees.add(i, emp);
    }

    // Search employee by name
    public Employee getEmployeeByName(String name) {
        for (Employee emp : employees) {
            if (emp.getName().equalsIgnoreCase(name)) {
                return emp; // Found
            }
        }
        return null; // Not found
    }

    // Display all employees grouped by first letter
    public void displayAll() {
        char currentGroup = '\0'; // keep track of current starting letter

        for (Employee emp : employees) {
            char firstChar = Character.toUpperCase(emp.getName().charAt(0));

            // Print group header if new group starts
            
            if (firstChar != currentGroup) {
                currentGroup = firstChar;
                System.out.println("\nEmployees starting with '" + currentGroup + "':");
            }

            System.out.println("   " + emp);
        }
    }
}

// Main class
public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDatabase db = new EmployeeDatabase();

        while (true) {
            System.out.println("\n--- Employee Database Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee by Name");
            System.out.println("3. Display All Employees");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:    // Display all employees grouped by first letter

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter address: ");
                    String address = sc.nextLine();
                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();

                    db.addEmployee(new Employee(name, address, salary));
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    System.out.print("Enter employee name to search: ");
                    String searchName = sc.nextLine();
                    Employee emp = db.getEmployeeByName(searchName);

                    if (emp != null) {
                        System.out.println("Employee Found: " + emp);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                    
                case 3:
                    db.displayAll();
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}