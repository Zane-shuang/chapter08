package com.zane.Homework1.Homework13;

public class Student extends Person{
    private int stu_id;

    public Student(String name, char sex, int age, int stu_id) {
        super(name, sex, age);
        this.stu_id = stu_id;
    }

    public void study(){
        System.out.println("我会好好学习");
    }

    @Override
    public String play() {
        return super.play() + "足球";
    }

    @Override
    public void printInfo() {
        System.out.println("学生的信息:");
        super.printInfo();
        System.out.println("学号:" + stu_id);
        study();
        System.out.println(play());
        System.out.println("---------------------");
    }
}
