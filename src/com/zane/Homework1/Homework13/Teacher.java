package com.zane.Homework1.Homework13;

public class Teacher extends Person{
    private int work_age;

    public Teacher(String name, char sex, int age, int work_age) {
        super(name, sex, age);
        this.work_age = work_age;
    }

    public void teach(){
        System.out.println("我会认真教学");
    }

    @Override
    public String play() {
        return super.play() + "象棋";
    }

    @Override
    public void printInfo() {
        System.out.println("老师的信息:");
        super.printInfo();
        System.out.println("工龄:" + work_age);
        teach();
        System.out.println(play());
        System.out.println("---------------------");
    }
}
