package com.zane.interface_;

public class Camera implements USB_Interface {
    @Override
    public void start() {
        System.out.println("相机开始工作...");
    }

    @Override
    public void stop() {
        System.out.println("相机停止工作...");
    }
}

abstract class AAAA implements USB_Interface{

}