import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String email;

    public Employee(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

class EmployeeView {
    public void showEmployee(Employee employee) {
        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Email: " + employee.getEmail());
        System.out.println("----------------------");
    }

    public void showAllEmployees(ArrayList<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No Employees Found.");
        } else {
            for (Employee e : employees) {
                showEmployee(e);
            }
        }
    }
}

class EmployeeController {
    private ArrayList<Employee> employees = new ArrayList<>();
    private EmployeeView view;

    public EmployeeController(EmployeeView view) {
        this.view = view;
    }

    public void addEmployee(int id, String name, String email) {
        employees.add(new Employee(id, name, email));
    }

    public void editEmployee(int id, String name, String email) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(name);
                e.setEmail(email);
                System.out.println("Employee Updated.");
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }

    public void displayEmployees() {
        view.showAllEmployees(employees);
    }
}

public class LabTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        EmployeeView view = new EmployeeView();
        EmployeeController controller = new EmployeeController(view);

        int choice;

        do {
            System.out.println("1. Add Employee");
            System.out.println("2. Edit Employee");
            System.out.println("3. Display Employees");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Email: ");
                    String email = input.nextLine();

                    controller.addEmployee(id, name, email);
                    break;

                case 2:
                    System.out.print("Enter Employee ID to Edit: ");
                    int editId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = input.nextLine();

                    controller.editEmployee(editId, newName, newEmail);
                    break;

                case 3:
                    controller.displayEmployees();
                    break;

                case 4:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 4);
    }
}