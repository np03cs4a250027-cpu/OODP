abstract class Employees {
    String name;

    Employees(String name) {
        this.name = name;
    }
    abstract double calculateSalary();

    void getDetails() {
        System.out.println("Employee Name: " + name);
    }
}

class FullTimeEmployee extends Employees {
    double monthlySalary;

    FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employees {
    double hourlyWage;
    int hoursWorked;

    PartTimeEmployee(String name, double hourlyWage, int hoursWorked) {
        super(name);
        this.hourlyWage = hourlyWage;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hourlyWage * hoursWorked;
    }
}

public class Task9 {
    public static void main(String[] args) {

        FullTimeEmployee emp1 =
                new FullTimeEmployee("Yugal", 50000);

        PartTimeEmployee emp2 =
                new PartTimeEmployee("Ram", 500, 60);

        System.out.println("Full-Time Employee");
        emp1.getDetails();
        System.out.println("Salary: Rs. " + emp1.calculateSalary());

        System.out.println("\nPart-Time Employee");
        emp2.getDetails();
        System.out.println("Salary: Rs. " + emp2.calculateSalary());
    }
}