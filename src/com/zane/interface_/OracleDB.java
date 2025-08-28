package com.zane.interface_;

public class OracleDB implements DBInterface {
    @Override
    public void connect() {
        System.out.println("打开Oracle");
    }

    @Override
    public void close() {
        System.out.println("关闭Oracle");
    }
}
