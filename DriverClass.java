package org.example;



import java.util.Scanner;

public class DriverClass {

    public static void main(String[] args) {

        // Todo 5
        Student student_1 =new Student("James", 20);

        // Todo 8
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student's gpa: " + student_1.getName() + ": ");
        double gpaInput = scanner.nextDouble();
        student_1.setGpa(gpaInput);
        scanner.close();

        System.out.println(student_1);


    }
}
