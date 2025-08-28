package com.zane.annotaton;

public class test {
    public static void main(String[] args) {
        A a = new A();
        a.hi();
    }
}

@Deprecated
class A{
    public int n1 = 10;
    public void hi(){
        System.out.println("hi!");
    }
}
