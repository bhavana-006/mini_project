
import java.util.Scanner;

public class emp{

    private String employeeName;
    private int age;
    private String gender;
    private String email;
    private String department;
    private String city;
    private String employeeid;
    private String designation;
    private double salary;

    public void setemployName(String employName) {
        this.employeeName = employName;
    }

    public String getemployName() {
        return employeeName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setEmployid(String employid) {
        this.employeeid = employid;
    }

    public String getEmployid() {
        return employeeid;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDesignation() {
        return designation;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        emp e = new emp();

        System.out.println("Enter employee name:");
        e.setemployName(sc.nextLine());

        System.out.println("Enter employee age:");
        e.setAge(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter gender:");
        e.setGender(sc.nextLine());

        System.out.println("Enter employee email:");
        e.setEmail(sc.nextLine());

        System.out.println("Enter employee department:");
        e.setDepartment(sc.nextLine());

        System.out.println("Enter employee city:");
        e.setCity(sc.nextLine());

        System.out.println("Enter employee ID:");
        e.setEmployid(sc.nextLine());

        System.out.println("Enter employee designation:");
        e.setDesignation(sc.nextLine());

        System.out.println("Enter employee salary:");
        e.setSalary(sc.nextDouble());



        System.out.println("Employee Name: " + e.getemployName());
        System.out.println("Employee Age: " + e.getAge());
        System.out.println("Employee Gender: " + e.getGender());
        System.out.println("Employee Email: " + e.getEmail());
        System.out.println("Employee Department: " + e.getDepartment());
        System.out.println("Employee City: " + e.getCity());
        System.out.println("Employee ID: " + e.getEmployid());
        System.out.println("Employee Designation: " + e.getDesignation());
        System.out.println("Employee Salary: " + e.getSalary());

        sc.close();
    }
}
