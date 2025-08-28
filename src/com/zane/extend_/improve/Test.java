package com.zane.extend_.improve;

import com.zane.extend_.improve.Pupil;

public class Test {
    public static void main(String[] args) {
        Pupil pupil = new Pupil();
        pupil.name = "宁宁";
        pupil.age = 20;
        pupil.setScore(95.0);
        pupil.testing();
        pupil.showInfo();
    }
}
