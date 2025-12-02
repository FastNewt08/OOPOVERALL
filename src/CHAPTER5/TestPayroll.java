package CHAPTER5;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

interface Payable{
    public double calculatePay();
    public String getEmployeeName();
    public boolean isActive();
}
abstract class Employee implements Payable{
    private String name;
    private String id;
    private boolean active;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
        this.active = true;
    }

    @Override
    public String getEmployeeName() {
        return this.name;
    }

    @Override
    public boolean isActive() {
        return active;
    }
    @Override
    public abstract double calculatePay();

    public abstract double getBonus();
}
class FullTime extends Employee{

    private double monthlyRate;
    private int monthsWorked;

    public FullTime(String name, String id, double monthlyRate, int monthsWorked) {
        super(name, id);
        this.monthlyRate = monthlyRate;
        this.monthsWorked = monthsWorked;
    }

    @Override
    public double calculatePay() {
        return monthlyRate * monthsWorked;
    }

    @Override
    public double getBonus() {
        return calculatePay() * 0.10;
    }
}
class PartTime extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    public PartTime(String name, String id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double getBonus() {
        return 500;
    }
}
class Intern extends Employee{
    private double allowance;

    public Intern(String name, String id, double allowance) {
        super(name, id);
        this.allowance = allowance;
    }

    @Override
    public double calculatePay() {
        return allowance;
    }

    @Override
    public double getBonus() {
        return 0;
    }
}
public class TestPayroll {
//    static ArrayList<Employee> employees = new ArrayList<>();
//    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Basic info
        String name = JOptionPane.showInputDialog("Enter Employee Name:");
        String id = JOptionPane.showInputDialog("Enter Employee ID:");

        // Choose employee type
        String[] options = {"Full-Time", "Part-Time", "Intern"};
        int choice = JOptionPane.showOptionDialog(null,
                "Select Employee Type",
                "Employee Type",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options, options[0]
        );

        Employee emp = null;

        // Full-Time
        if (choice == 0){
            double rate = Double.parseDouble(JOptionPane.showInputDialog("Enter Monthly Rate:"));
            int months = Integer.parseInt(JOptionPane.showInputDialog("Enter Months Worked:"));
            emp = new FullTime(name, id, rate, months);

        } else if (choice == 1) {
            double rate = Double.parseDouble(JOptionPane.showInputDialog("Enter Daily Rate:"));
            int hours = Integer.parseInt(JOptionPane.showInputDialog("Enter Hours Worked:"));
            emp = new PartTime(name, id, rate, hours);

        } else {
            double allowance = Double.parseDouble(JOptionPane.showInputDialog("Enter Monthly Allowance:"));
            emp = new Intern(name, id, allowance);
        }

        // Computations
        double salary = emp.calculatePay();
        double bonus = emp.getBonus();
        double total = salary + bonus;

        // Output
        JOptionPane.showMessageDialog(null,
                "Employee: " + emp.getEmployeeName() +
                        "\nSalary: ₱" + salary +
                        "\nBonus: ₱" + bonus +
                        "\n-----------------------" +
                        "\nTotal Pay: ₱" + total);

        // Console output
        System.out.println("Employee: " + emp.getEmployeeName());
        System.out.println("Salary: ₱" + salary);
        System.out.println("Bonus: ₱" + bonus);
        System.out.println("Total Pay: ₱" + total);

    }
}
