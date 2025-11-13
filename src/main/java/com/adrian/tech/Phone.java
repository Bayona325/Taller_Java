package com.adrian.tech;

public class Phone extends Device {
    public Phone() {
        super();
        System.out.println("Phone ready");
    }

    public void call(String number) {
        System.out.println("Calling " + number + "...");
    }
}