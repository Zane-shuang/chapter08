package com.zane.interface_;

public class Computer {
    public void work(USB_Interface usb_interface){
        usb_interface.start();
        usb_interface.stop();
    }
}
