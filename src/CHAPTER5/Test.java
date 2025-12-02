package CHAPTER5;

import javax.swing.*;

abstract class Vehicle implements Rentable{
    private String licensePlate;
    private String fuelType;
    private boolean isAvailable;

    public Vehicle(String licensePlate, String fuelType) {
        this.licensePlate = licensePlate;
        this.fuelType = fuelType;
        this.isAvailable = false;

    }

    @Override
    public String getItemName() {
        return licensePlate;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }
    abstract double getFuelEfficiency();

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
class Motorcycle extends Vehicle{
    private double engineSize;

    public Motorcycle(String licensePlate, String fuelType, double engineSize) {
        super(licensePlate, fuelType);
        this.engineSize = engineSize;
    }

    @Override
    double getFuelEfficiency() {
        return engineSize * 0.30;
    }

    @Override
    public double calculateRentalCost(int days) {
        return days * 92;
    }

    public void displayMotorcycleInfo(){
        System.out.println("Motor License Plate: " + super.getItemName());
        System.out.println("Motor Engine Size: " + engineSize);
        System.out.println();
    }
}
class Car extends Vehicle{
    private int numOfSeats;

    public Car(String licensePlate, String fuelType, int numOfSeats) {
        super(licensePlate, fuelType);
        this.numOfSeats = numOfSeats;
    }

    @Override
    double getFuelEfficiency() {
        return (double) 100 / numOfSeats;
    }

    @Override
    public double calculateRentalCost(int days) {
        return 137.5 * days * numOfSeats;
    }
    public void displayCarInfo(){
        System.out.println("Car License Plate: " + super.getItemName());
        System.out.printf("Car Fuel Efficiency: %.2f%n" , getFuelEfficiency());
        System.out.println("Car Seat Number: " + numOfSeats);
        System.out.println();
    }
}
class Equipment implements Rentable{
    private String equipmentType;
    private boolean isAvailable;

    public Equipment(String equipmentType) {
        this.equipmentType = equipmentType;
        this.isAvailable = false;
    }
    @Override
    public double calculateRentalCost(int days) {
        return days * 55;
    }

    @Override
    public String getItemName() {
        return equipmentType;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean availability) {
        isAvailable = availability;
    }
}
interface Rentable{
    public double calculateRentalCost (int days);
    public String getItemName();
    public boolean isAvailable();
}
public class Test {
    public static void main(String[] args) {
        //Equipment
        String eType = JOptionPane.showInputDialog("Enter Equipment Type");
        Equipment equipment = new Equipment(eType);

        //Car
        String cPlate = JOptionPane.showInputDialog("Enter Car License Plate");
        String fuelType = JOptionPane.showInputDialog("Enter Car Fuel Type");
        int numOfSeats = Integer.parseInt(JOptionPane.showInputDialog("Enter Number of Seats"));
        Car car = new Car(cPlate, fuelType, numOfSeats);
        car.displayCarInfo();

        //Motorcycle
        String mPlate = JOptionPane.showInputDialog("Enter Motor License Plate");
        String fuelType1 = JOptionPane.showInputDialog("Enter Motor Fuel Type");
        double engineSize = Double.parseDouble(JOptionPane.showInputDialog("Enter Engine Size"));
        Motorcycle motorcycle = new Motorcycle(mPlate, fuelType1, engineSize);
        motorcycle.displayMotorcycleInfo();


        int daysEquip = Integer.parseInt(JOptionPane.showInputDialog("Enter Days of rental for Equipment"));
        int daysCar = Integer.parseInt(JOptionPane.showInputDialog("Enter Days of rental for Car"));
        int daysMotor = Integer.parseInt(JOptionPane.showInputDialog("Enter Days of rental for Motorcycle"));

        JOptionPane.showMessageDialog(null, "Equipment Rental: " + equipment.calculateRentalCost(daysEquip));
        JOptionPane.showMessageDialog(null, "Car Rental: " + car.calculateRentalCost(daysCar));
        JOptionPane.showMessageDialog(null, "Motor Rental: " + motorcycle.calculateRentalCost(daysMotor));

        System.out.println("Equipment Rental: " + equipment.calculateRentalCost(daysEquip));
        System.out.println("Car Rental: " + car.calculateRentalCost(daysCar));
        System.out.println("Motorcycle Rental: " + motorcycle.calculateRentalCost(daysMotor));


    }
}