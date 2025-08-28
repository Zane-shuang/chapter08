package com.zane.Homework1.Homework09;

public class LabeledPoint extends Point {
    private String label;

    public LabeledPoint(String label, double x, double y ) {
        super(x, y);
        this.label = label;
    }
}
