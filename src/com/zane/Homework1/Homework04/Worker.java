package com.zane.Homework1.Homework04;

public class Worker extends Employee{
    public Worker(String name, double daySal, int workDays, double grade) {
        super(name, daySal, workDays, grade);
    }

    @Override
    public void printSalary() {
        System.out.print("普通员工 ");
        super.printSalary();
    }
}
