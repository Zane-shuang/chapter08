package com.zane.Homework1.Homework04;

public class Hw04 {
    public static void main(String[] args) {
        Manager ning = new Manager("Ning", 1000, 20, 1.2);

        ning.setBonus(3000);
        ning.printSalary();

        Worker zane = new Worker("zane", 2000, 25, 1.0);
        zane.printSalary();
    }
}
