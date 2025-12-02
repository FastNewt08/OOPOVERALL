package StudentLABQuiz;

import java.util.Scanner;

public class Student {
    private String name;
    private int age;
    private double [] grades;
    private static int totalStudents = 0;

    public Student(String name, int age, int size) {
        this.name = name;
        this.age = age;
        this.grades = new double[size];
        totalStudents++;
    }

    public String getName() {
        return name;
    }

    public void setGrades (int subjectIndex, double grade){
        if (subjectIndex >= 0 && subjectIndex < grades.length){
            grades[subjectIndex] = grade;
        } else {
            System.out.println("Invalid subject number");
        }
    }

    public int getAge() {
        return age;
    }

    public double[] getGrade() {
        return grades;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
    public double calculateGrades(){
        double sum = 0;
        for (int i = 0; i < getGrade().length; i++){
            sum += grades[i];
        }
        return sum/getGrade().length;
    }
    public String toString(){
        return "Name: " + getName()  + ", Age: " + getAge() + ", Average: " + calculateGrades();
    }

    public static void main(String[] args) {
            addStudent();
    }
    static Scanner sc = new Scanner(System.in);
    public static void addStudent(){
        System.out.println("Enter Student name:");
        String name = sc.nextLine();
        System.out.println("Enter Student Age: ");
        int age = sc.nextInt();
        System.out.println("Enter Subject Counter: ");
        int count = sc.nextInt();

        Student student = new Student(name, age, count);
        for (int i = 0; i < count; i++) {
            System.out.println("Enter grades for subject " + (i + 1) + ": ");
            double grade = sc.nextDouble();
            student.setGrades(i, grade);
        }

        System.out.println(student.toString());

        if (student.calculateGrades() > 75){
            System.out.println("Results: Passed");
        } else {
            System.out.println("Results: Failed");
        }
    }
}
