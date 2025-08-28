package com.zane.single_;

public class Test {
    public static void main(String[] args) {
        Dog dog = Dog.getInstance();
        System.out.println(dog);

        Tiger tiger = Tiger.getInstance();

    }
}

//懒汉
class Tiger{
    private String name;
    private static Tiger tiger ;

    private Tiger(String name) {
        this.name = name;
    }

    public static Tiger getInstance() {
        if (tiger == null) {
            tiger = new Tiger("宁宁");
        }
        return tiger;
    }

    @Override
    public String toString() {
        return "Tiger{" +
                "name='" + name + '\'' +
                '}';
    }
}

//饿汉
class Dog{
    private String name;

    private static Dog dog = new Dog("宁宁");

    private Dog(String name) {
        this.name = name;
    }

    public static Dog getInstance() {
        return dog;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                '}';
    }
}



