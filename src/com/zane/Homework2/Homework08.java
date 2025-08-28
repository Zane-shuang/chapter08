package com.zane.Homework2;

public class Homework08 {
    public static void main(String[] args) {
        Color blue = Color.BLUE;
        blue.show();

        switch (blue) {
            case RED:
                System.out.println("red");
                break;
            case GREEN:
                System.out.println("green");
                break;
            case BLUE:
                System.out.println("blue");
                break;
            default:
                System.out.println("default");
        }
    }
}

interface IA{
    void show();
}

enum Color implements IA{
    RED(255,0,0),
    BLUE(0,0,255),
    BLACK(0,0,0),
    YELLOW(255,255,0),
    GREEN(0,255,0);

    private int redValue;
    private int greenValue;
    private int blueValue;

    Color(int redValue, int greenValue, int blueValue) {
        this.redValue = redValue;
        this.greenValue = greenValue;
        this.blueValue = blueValue;
    }

    @Override
    public void show() {
        System.out.println("属性值为:" + redValue + "," +  greenValue + "," + blueValue);
    }
}
