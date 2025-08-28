package com.zane.Homework2;

public class Homework07 {
    public static void main(String[] args) {
        Car car = new Car(27);
        car.getAir().flow();
    }
}

class Car{
    private double temperature;

    public Car(double temperature) {
        this.temperature = temperature;
    }

    class Air{
        public void flow(){
            if(temperature > 40){
                System.out.println("冷风");
            }else if(temperature < 0){
                System.out.println("暖气");
            }else {
                System.out.println("关闭空调");
            }
        }
    }

    public Air getAir(){
        return new Air();
    }
}
