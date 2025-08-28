package com.zane.Homework1.Homework10;

public class Homework10 {
    public static void main(String[] args) {
        Doctor doctor1 = new Doctor("Ning", 20, "nurse", '女', 20000000);
        Doctor doctor2 = new Doctor("Ning", 20, "nurse", '女', 20000000);
        System.out.println(doctor1.equals(doctor2));
    }
}
