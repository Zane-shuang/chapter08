package com.zane.poly_.polyarr;

public class PolyArr {
    public static void main(String[] args) {
        Person[] persons = new Person[5];
        persons[0] = new Person("A", 20);
        persons[1] = new Student("B", 18, 100);
        persons[2] = new Student("C", 20, 80);
        persons[3] = new Teacher("D", 40, 20000);
        persons[4] = new Teacher("E", 50, 25000);

        for (int i = 0; i < persons.length; i++) {
            System.out.println(persons[i].say());
            if (persons[i] instanceof Student) {
                Student person = (Student) persons[i];
                person.study();
            } else if (persons[i] instanceof Teacher) {
                Teacher person = (Teacher) persons[i];
                person.teach();
            } else if (persons[i] instanceof Person) {

            } else {
                System.out.println("类型有误！");
            }
        }
    }
}
