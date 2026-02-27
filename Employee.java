class Employee {

    private String firstname;
    private String lastname;
    private double salary;

    public Employee(String firstname, String lastname, double salary) 
   {
        this.firstname = firstname;
        this.lastname = lastname;

        if (salary > 0)
            this.salary = salary;
        else
            this.salary = 0.0;
    }

    public String getFirstName() 
    {
        return firstname;
    }

    public String getLastName() 
    {
        return lastname;
    }

    public double getSalary() 
    {
        return salary;
    }
    public void setSalary(double salary) {
        if (salary > 0)
            this.salary = salary;
    }

    public double yearlySalary() 
    {
        return salary * 12;
    }

public class EmployeeTest 
{
    public static void main(String[] args) 
    {

        Employee e1 = new Employee("Rahul", "Sharma", 20000);
        Employee e2 = new Employee("Amit", "Patil", 25000);

        System.out.println("Yearly Salary:");
        System.out.println(e1.getFirstName() + ": " + e1.yearlySalary());
        System.out.println(e2.getFirstName() + ": " + e2.yearlySalary());

        e1.setSalary(e1.getSalary() * 1.10);
        e2.setSalary(e2.getSalary() * 1.10);

        System.out.println("\nAfter 10% Raise:");
        System.out.println(e1.getFirstName() + ": " + e1.yearlySalary());
        System.out.println(e2.getFirstName() + ": " + e2.yearlySalary());
    }
}
}