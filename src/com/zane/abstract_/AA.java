package com.zane.abstract_;

public class AA extends Template{
    public void job(){
        long num = 0;
        for(int i = 1; i < 10000000; i++){
            num += i;
        }
    }
}
