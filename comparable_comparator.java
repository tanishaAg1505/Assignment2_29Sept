import java.util.*;
class Employee implements Comparable<Employee> {//  Comparable is used  for natural sorting
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public String toString() {
        return id + " - " + name + " - " + department + " - " + salary;
    }

    @Override
    public int compareTo(Employee e) {
        int deptCompare = this.department.compareTo(e.department);
        if (deptCompare != 0) return deptCompare;

        int nameCompare = this.name.compareTo(e.name);
        if (nameCompare != 0) return nameCompare;

        return Double.compare(this.salary, e.salary);

    }
}

// Comparator is used for custom sorting: Department & Name ascending, Salary descending
class CustomSort implements Comparator<Employee> {
    public int compare(Employee e1, Employee e2) {

//      	Custom Sorting (Department & Name( ascending), Salary (descending))
//        int deptCompare = e1.getDepartment().compareTo(e2.getDepartment());
//        if (deptCompare != 0) return deptCompare;

//        int nameCompare = e1.getName().compareTo(e2.getName());
//        if (nameCompare != 0) return nameCompare;

        // normal Salary descending
        return Double.compare(e2.getSalary(), e1.getSalary());
    }
}
public class comparable_comparator {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Ujjwal", "HR", 80000));
        employees.add(new Employee(102, "Aman", "IT", 55000));
        employees.add(new Employee(103, "Tanisha", "IT", 60000));
        employees.add(new Employee(104, "Sneha", "HR", 45000));
        employees.add(new Employee(105, "Advaitha", "Finance", 50000));
        employees.add(new Employee(106, "Tina", "Finance", 70000));
        employees.add(new Employee(107, "Taniya", "Finance", 50000));
        employees.add(new Employee(108, "Dewanshi", "Finance", 50000));

        // Natural sorting (Comparable)
        System.out.println("Natural Sorting (Comparable: Department → Name → Salary (all in ascending) ");
        Collections.sort(employees);
        Iterator<Employee> it1 = employees.iterator();
        while (it1.hasNext()) {
            System.out.println(it1.next());
        }

        // Custom sorting (Comparator)
        System.out.println("\nCustom Sorting (Department & Name( ascending), Salary (descending))");
        Collections.sort(employees, new CustomSort());
        Iterator<Employee> it2 = employees.iterator();
        while (it2.hasNext()) {
            System.out.println(it2.next());
        }
    }
}
