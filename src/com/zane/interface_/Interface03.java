package com.zane.interface_;

public class Interface03 {
    public static void main(String[] args) {

    }
}
interface IA{
    void say();
    void hi();
}

interface IB{
    void say();
    void hi();
}

class Cat implements IA,IB {

    @Override
    public void say() {

    }

    @Override
    public void hi() {

    }
}

