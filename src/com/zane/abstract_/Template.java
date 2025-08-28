package com.zane.abstract_;

abstract public class Template {
    abstract public void job();
    public void calculateTime(){
        long start = System.currentTimeMillis();
        long num = 0;
        job();
        long end = System.currentTimeMillis();
        System.out.println("执行时间:" + (end-start));
    }
}
