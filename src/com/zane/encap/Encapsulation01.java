package com.zane.encap;

public class Encapsulation01 {
    public static void main(String[] args) {
        Person person = new Person();
        person.setName("YangRuiNing");
        person.setAge(20);
        person.setSalary(30000);
        System.out.println(person.info());

        Person zane = new Person("zane",2000,30000);
        System.out.println(zane.info());
    }
}

class Person{
    public String name;
    private int age;
    private double salary;

    public Person() {
    }

    public Person(String name, int age, double salary) {
//        this.name = name;
//        this.age = age;
//        this.salary = salary;
        setName(name);
        setAge(age);
        setSalary(salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.length() >=2 && name.length() <=6){
            this.name = name;
        } else{
            System.out.println("名字长度不对，需要2-6字符");
            this.name = "呆呆";
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age >= 1 && age <= 120){
            this.age = age;
        } else{
            System.out.println("年龄需要在1-120之间,默认18岁");
            this.age = 18;
        }

    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String info(){
        return "name:"+name+",age:"+age+",salary:"+salary;
    }
}
