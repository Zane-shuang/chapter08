package com.zane.single_;

import java.sql.SQLOutput;

/**
 * 懒汉式
 */

public class SingleTon02 {
    public static void main(String[] args) {
//        System.out.println(Cat.n1);
//        System.out.println(Cat.getInstance());
        Runtime rt = Runtime.getRuntime();
        System.out.println(rt);
    }
}

class Cat{
    private String name;
    private static Cat cat;
    public static int n1 = 10;

    private Cat(String name) {
        this.name = name;
    }

    public static Cat getInstance(){
        if(cat == null){
            cat = new Cat("宁宁");
        }
        return cat;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                '}';
    }
}
