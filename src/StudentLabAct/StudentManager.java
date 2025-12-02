package StudentLabAct;

import java.util.Scanner;

class Student{
    private String name;
    private int age;
    private String studentId;
    private double gpa;
    private static int studentCount = 0;

    public Student(String name, int age, String studentId, double gpa) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.gpa = gpa;
        studentCount++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0){
            return;
        }
        this.age = age;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 65 || gpa > 100){
            return;
        }
        this.gpa = gpa;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void study(){
        System.out.println(getName() + " is studying.");
    }
    public void displayInfo(){
        System.out.println("Student Name: " + getName());
        System.out.println("Student Age: " + getStudentId());
        System.out.println("Student Id: " + getStudentId());
        System.out.println("Student GPA: " + getGpa());
        System.out.println("-----------------------------------");
    }
}
public class StudentManager {
    public static Scanner sc = new Scanner(System.in);
    public static Student [] students = new Student[10];
    public static int studentCount = 0;

    public static void addStudent(){
        System.out.println("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.println("Enter Student Age: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Student ID: ");
        String id = sc.nextLine();
        System.out.println("Enter Student GPA: ");
        double gpa = sc.nextDouble(); sc.nextLine();

        students[studentCount++] = new Student(name,age,id, gpa);
    }

    public static int findStudent (String id){
        int index = - 1;
        for (int i = 0; i < studentCount; i++){
            if (students[i].getStudentId().equalsIgnoreCase(id)){
                index = i;
                return index;
            }
        }
        return index;
    }

    public static void removeStudent(){

        if (studentCount == 0){
            System.out.println("Empty List.");
            return;
        }
        System.out.println("Enter Student ID to remove: ");
        String id = sc.nextLine();
        int index = findStudent(id);
        boolean removed = false;
        for (int i = index; i < studentCount; i++){
            System.out.println(i);
            students[i] = students[i + 1];
            removed = true;
        }
        students[--studentCount] = null;
        System.out.println("Student with ID: " + id + " was removed.");
        if (!removed){
            System.out.println("Student not Found.");
        }
    }
    public static void displayAllStudent(){
        if (studentCount == 0){
            System.out.println("No Students to display.");
            return;
        }
        for (int i = 0; i < studentCount; i++){
            students[i].displayInfo();
        }
    }
    public static void displayMenu(){
        System.out.println("=== Student Management System ===");
        System.out.println("A. Add Student");
        System.out.println("B. Remove Student by Id");
        System.out.println("C. Display all Student");
        System.out.println("D. Exit");
        System.out.println("Choose an option: ");
    }
    public static void main(String[] args) {
        String input = "";
        do{
            displayMenu();
            input = sc.nextLine();

            switch (input.toUpperCase()){
                case "A":
                    addStudent();
                    break;
                case "B":
                    removeStudent();
                    break;
                case "C":
                    displayAllStudent();
                    break;
            }
        } while (!input.equalsIgnoreCase("D"));
        System.out.println("Exiting");
    }
}
