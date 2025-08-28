package com.zane.final_;

public class FinalDetail02 {
    public static void main(String[] args) {
        System.out.println(AA.num);
    }
}

class AA{
    public final static int num = 10;
    static{
        System.out.println("AA 静态代码块被调用");
    }
}
