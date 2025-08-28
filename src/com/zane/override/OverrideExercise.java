package com.zane.override;

public class OverrideExercise {
    public static void main(String[] args) {
        Person person = new Person("Ning",20);
        System.out.println(person.say());

        Student zane = new Student("zane", 20, 123456, 100);
        System.out.println(zane.say());
    }
}


