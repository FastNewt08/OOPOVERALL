package A16ExceptionHandling;

import java.util.Scanner;

interface GradeCheck{
    void validateGrade (double grade) throws InvalidGradeException;
}
class InvalidGradeException extends Exception{
    public InvalidGradeException(String message) {
        super(message);
    }
}
class StudentGrade implements GradeCheck{

    @Override
    public void validateGrade(double grade) throws InvalidGradeException {
        if (grade < 0 || grade > 100){
            throw new InvalidGradeException("Grade must be greater than 0 and less than 100.");
        } else{
            System.out.println("Grade " + grade + " is valid.");
        }
    }
}
public class GradeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Grade: ");
        double grade = sc.nextDouble();

        StudentGrade s1 = new StudentGrade();

        try{
            s1.validateGrade(grade);
        } catch (InvalidGradeException e) {
            System.out.println("Error: " + e.getMessage());;
        }
    }
}
