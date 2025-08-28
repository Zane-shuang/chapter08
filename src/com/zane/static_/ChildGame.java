package com.zane.static_;

public class ChildGame {
    public static void main(String[] args) {
        Child a = new Child("A");
        a.join();
        Child b = new Child("B");
        b.join();
        Child c = new Child("C");
        c.join();
        Child d = new Child("D");
        d.join();

        //类变量可以用类名访问
        System.out.println(Child.count);
    }
}

class Child{
    private String name;
    //count 类变量(静态变量)
    public static int count = 0;

    public Child(String name) {
        this.name = name;
    }

    public void join(){
        System.out.println(name + " 加入游戏...");
        count++;
    }
}
