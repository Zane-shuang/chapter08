package com.zane.innerClass;

public class LocalInnerClass {
    public static void main(String[] args) {
        new Outer().m1();
    }
}

class Outer{
    private int n1 = 100;

    private void m2(){
        System.out.println("Outer m2()");
    }

    public void m1(){
        final class Inner{
            private int n1 = 80;

            public void f1(){
                System.out.println("n1=" + Outer.this.n1);
                m2();
            }
        }
        Inner inner = new Inner();
        inner.f1();
    }
}
