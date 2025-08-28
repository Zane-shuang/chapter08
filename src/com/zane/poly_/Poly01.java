package com.zane.poly_;

public class Poly01 {
    public static void main(String[] args) {
        Master zane = new Master("zane");
        Dog dog = new Dog("呆呆");
        Bone bone = new Bone("大棒骨");

        zane.feed(dog,bone);

        Cat cat = new Cat("胖猫");
        Fish fish = new Fish("麦当劳");

        zane.feed(cat,fish);

        //Animal a = new Dog("a");
    }
}
