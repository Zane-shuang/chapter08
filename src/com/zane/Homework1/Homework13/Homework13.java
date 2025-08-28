package com.zane.Homework1.Homework13;

public class Homework13 {
    public static void main(String[] args) {
        Person[] people = new Person[4];
        people[0] = new Student("A",'男',17,23013079);
        people[1] = new Student("B",'男',20,23013080);
        people[2] = new Teacher("C",'女',35,10);
        people[3] = new Teacher("D",'女',50,28);

        new Homework13().bubbleSort(people);

        for (int i = 0; i < people.length; i++) {
            //people[i].printInfo();
            new Homework13().test(people[i]);
        }
    }

    public void bubbleSort(Person[] people){
        for(int i=0;i<people.length-1;i++){
            for(int j=0;j<people.length-1-i;j++){
                if(people[j].getAge()<people[j+1].getAge()){
                    Person temp = people[j];
                    people[j] = people[j+1];
                    people[j+1] = temp;
                }
            }
        }
    }

    public void test(Person p){
        if(p instanceof Student){
            ((Student)p).study();
        } else if(p instanceof Teacher){
            ((Teacher)p).teach();
        } else {
            System.out.println("do nothing...");
        }
    }
}
