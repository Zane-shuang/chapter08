package com.zane.final_;

public class FinalDetail01 {
    public static void main(String[] args) {
        son s = new son();
        s.hi();
    }
}

class A{
    public final double TAX_RATE1 = 0.1;
    public final double TAX_RATE2;
    public final double TAX_RATE3;

    public A() {
        TAX_RATE2 = 0.2;
    }

    {
        TAX_RATE3 = 0.3;
    }
}

class B{
    public static final double TAX_RATE1 = 0.1;
    public static final double TAX_RATE2;
    public static final double TAX_RATE3;

    static {
        TAX_RATE3 = 0.3;
        TAX_RATE2 = 0.3;
    }
}

class father{
    public final void hi(){
        System.out.println("father hi方法被调用");
    }
}

class son extends father{

}