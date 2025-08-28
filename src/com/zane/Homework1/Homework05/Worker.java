package com.zane.Homework1.Homework05;

public class Worker extends Employee{
    public Worker(String name, double baseSal) {
        super(name, baseSal);
    }

    @Override
    public void printSalary() {
        System.out.print("工人 ");
        super.printSalary();
    }
}
