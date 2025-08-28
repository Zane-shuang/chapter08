package com.zane.codeblock;

public class CodeBlockDetail01 {
    public static void main(String[] args) {
//        AA aa = new AA();
//        BB bb = new BB();
//        System.out.println(CC.n);
//        DD dd1 = new DD();
//        DD dd2 = new DD();
        System.out.println(DD.n1);
        System.out.println(DD.n1);
        DD dd = new DD();
        System.out.println(dd.n1);
    }
}

class DD{
    public static int n1 = 29;

    static {
        System.out.println("DD 静态代码块被执行...");
    }
    {
        System.out.println("DD 普通代码块...");
    }
}

class CC{
    public static int n = 100;

    static {
        System.out.println("CC 静态代码块被执行...");
    }
}

class AA{
    static {
        System.out.println("AA 静态代码块被执行...");
    }
}

class BB extends AA{
    static {
        System.out.println("BB 静态代码块被执行...");
    }
}