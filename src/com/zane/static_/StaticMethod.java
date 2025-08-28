package com.zane.static_;

public class StaticMethod {
    public static void main(String[] args) {
        Stu zane = new Stu("zane");
        Stu.payFee(100);

        Stu ning = new Stu("Ning");
        Stu.payFee(200);

        Stu.showFee();

        for (int i = 0; i < args.length; i++) {
            System.out.println(args[i]);
        }
    }
}

class Stu{
    private String name;
    private static double fee = 0;

    public Stu(String name) {
        this.name = name;
    }

    public static void payFee(double fee){
        Stu.fee += fee;
        System.out.println(new Stu("zane").name);
        //System.out.println(name);
    }

    public static void showFee(){
        System.out.println("总学费为:" + Stu.fee);
    }
}
