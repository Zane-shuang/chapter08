package com.zane.equals_;

public class EqualsExercise01 {
    public static void main(String[] args) {
        Person person1 = new Person("zane", 20, '男');
        Person person2 = new Person("zane", 20, '男');

        System.out.println(person1.equals(person2));
        System.out.println(person1);

        person1 = null;
        System.gc();

        System.out.println("end...");
    }
}

class Person{
    private String name;
    private int age;
    private char gender;

    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj instanceof Person){
            Person person = (Person)obj;
            return this.name.equals(person.name) && this.age == person.age
                    && this.gender == person.gender;
        }
        return false;
    }

    public Person(String name, int age, char gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

//    @Override
//    public String toString() {
//        return "Person{" +
//                "name='" + name + '\'' +
//                ", age=" + age +
//                ", gender=" + gender +
//                '}';
//    }


    @Override
    protected void finalize() throws Throwable {
        System.out.println("销毁...");
    }
}
