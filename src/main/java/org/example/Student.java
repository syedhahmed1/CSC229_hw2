package org.example;



// Todo 1
public class Student extends Person {

    // todo 3
    private double gpa;

    // todo2
    private String address;

    // Todo 6
    public Student(String name, int age) {
        super(name, (short) age);
    }public double getGpa() {
        return gpa;
    }public void setGpa(double gpa) {
        this.gpa = gpa;
    }@Override
    public String getAddress() {
        return address;
    }@Override
    public void setAddress(String address) {
        this.address = address;
    }

    // Todo 7
    @Override
    public String toString() {
        return "Studentname='" + getName() + " age=" + getAge() + ", gpa=" + gpa + ", address='" + address + "";
    }
}
