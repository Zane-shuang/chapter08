package com.zane.innerClass;

public class MemberInnerClass {
    public static void main(String[] args) {
        Outer02 outer02 = new Outer02();
        Outer02.Inner02 inner02 = Outer02.getInner022();
    }
}

class Outer02{
    private static String name = "zane";
    public static int n1 = 10;

    private void hi(){
        System.out.println("hi()");
    }

    static class Inner02{
        public void say(){
            System.out.println(name + n1);
        }
    }

    public void t(){
        Inner02 inner02 = new Inner02();
        inner02.say();
    }

    public Inner02 getInner02(){
        return new Inner02();
    }

    public static Inner02 getInner022(){
        return new Inner02();
    }
}
