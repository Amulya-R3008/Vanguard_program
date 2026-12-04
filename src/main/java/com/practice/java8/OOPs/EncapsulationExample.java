package com.practice.java8.OOPs;


//bad - no encapsulation
class BadEmployee{
    public String name;
    public double salary;  //anyone can set salary = -50000
}
class Employee{
    private String name;
    private double salary;
    private String department;

    public Employee(String name, double salary, String department) {
        this.name = name;
        setSalary(salary);
        this.department = department;
    }

    private void setSalary(double salary) {
        if(salary<0){
            throw  new IllegalArgumentException("salary cant be negative");
        }
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "EncapsulationExample{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
public class EncapsulationExample {
    public static void main(String[] args) {
        Employee e = new Employee("abc", 222, "cs");
        System.out.println(e.getName()+" "+e.getSalary());
    }

}
