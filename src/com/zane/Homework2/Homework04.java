package com.zane.Homework2;

public class Homework04 {
    public static void main(String[] args) {
        Cellphone cellphone = new Cellphone();
        cellphone.testWork(new ICalculator() {
            @Override
            public double work(double n1, double n2) {
                return n1+n2;
            }
        },2,9);
    }
}

interface ICalculator{
    double work(double n1, double n2);
}

class Cellphone{
    public void testWork(ICalculator c,double n1,double n2){
        double res = c.work(n1,n2);
        System.out.println("计算结果:" + res);
    }
}
