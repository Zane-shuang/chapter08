package com.zane.Homework2;

public class Homework06 {
    public static void main(String[] args) {
        Person Tang = new Person("唐僧", new Horse());
        Tang.passRiver();
        Tang.common();
        Tang.passRiver();
        Tang.passRiver();
        Tang.common();
        Tang.passFireHill();
    }
}

interface Vehicle{
    void work();
}

class Horse implements Vehicle{
    @Override
    public void work() {
        System.out.println("马嘉祺");
    }
}

class Boat implements Vehicle{
    @Override
    public void work() {
        System.out.println("船船");
    }
}

class Plane implements Vehicle{
    @Override
    public void work() {
        System.out.println("飞机~");
    }
}

class Factory{
    private static Horse whiteHorse = new Horse();

    private Factory() {
    }

    public static Horse getHorse(){
        return whiteHorse;
    }

    public static Boat getBoat(){
        return new Boat();
    }

    public static Plane getPlane(){
        return new Plane();
    }
}

class Person{
    private String name;
    private Vehicle vehicle;

    public Person(String name, Vehicle vehicle) {
        this.name = name;
        this.vehicle = vehicle;
    }

    public void passRiver(){
        if(!(vehicle instanceof Boat)){
            vehicle = Factory.getBoat();
        }
        vehicle.work();
    }

    public void common(){
        if(!(vehicle instanceof Horse)){
            vehicle = Factory.getHorse();
        }
        vehicle.work();
    }

    public void passFireHill(){
        if(!(vehicle instanceof Plane)){
            vehicle = Factory.getPlane();
        }
        vehicle.work();
    }
}

