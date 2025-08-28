package com.zane.Homework2;

public class Homework05 {
    public static void main(String[] args) {
        new A().f1();
    }
}

class A{
    private String name = "hello";
    public void f1(){
        class B{
            private final String name = "zane";
            public void show(){
                System.out.println("NAME=" + name + "外部类的name=" + A.this.name);
            }
        }

        B b = new B();
        b.show();
    }
}
