package com.zane.innerClass;

public class AnonymousInnerClass {
    public static void main(String[] args) {
        new Outer01().method3();
    }
}

class Outer01{
    private int n1 = 10;
    public void method1(){
//        IA tiger = new Tiger();
//        tiger.cry();

        IA tiger = new IA(){
            public void cry(){
                System.out.println("老虎叫唤...");
            }
        };
        tiger.cry();
        tiger.cry();
        System.out.println("tiger运行类型:" + tiger.getClass());
    }

    public void method2(){
        Father father = new Father("zane"){
            @Override
            public void test() {
                System.out.println("匿名内部类重写test");
            }
        };
        father.test();
        System.out.println(father.getClass());
    }

    public void method3(){
        Animal dog = new Animal(){
            @Override
            void eat() {
                System.out.println("狗吃肉");
            }
        };
        dog.eat();
    }
}

interface IA{
    void cry();
}

//class Tiger implements IA{
//    public void cry(){
//        System.out.println("老虎咆哮...");
//    }
//}

class Father{
    private String name;

    public Father(String name) {
        this.name = name;
    }

    public void test(){}
}

abstract class Animal{
    abstract void eat();
}


