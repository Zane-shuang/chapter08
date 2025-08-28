package com.zane.Homework1.Homework10;

public class Doctor {
    private String name;
    private int age;
    private String job;
    private char gender;
    private double sal;

    public Doctor(String name, int age, String job, char gender, double sal) {
        this.name = name;
        this.age = age;
        this.job = job;
        this.gender = gender;
        this.sal = sal;
    }

    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj instanceof Doctor){
            Doctor doctor = (Doctor)obj;
            return (this.name.equals(doctor.name) && this.age == doctor.age && this.job.equals(doctor.job)
                    &&  this.gender == doctor.gender && this.sal==doctor.sal);
        }
        return false;
    }

}
