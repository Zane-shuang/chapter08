package com.zane.Homework1.Homework05;

public class Employee {
    private String name;
    private double baseSal;
    private int salMonth = 12;

    public Employee(String name, double baseSal) {
        this.name = name;
        this.baseSal = baseSal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSal() {
        return baseSal;
    }

    public void setBaseSal(double baseSal) {
        this.baseSal = baseSal;
    }

    public int getSalMonth() {
        return salMonth;
    }

    public void setSalMonth(int salMonth) {
        this.salMonth = salMonth;
    }

    public void printSalary() {
        System.out.println(name + "全年工资:" + (baseSal * salMonth));
    }
}
