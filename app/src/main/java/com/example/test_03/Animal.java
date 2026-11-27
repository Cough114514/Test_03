package com.example.test_03;

public class Animal {
    private int imageRes;
    private String name;
    private String desc;

    public Animal(int imageRes, String name, String desc) {
        this.imageRes = imageRes;
        this.name = name;
        this.desc = desc;
    }

    public int getImageRes() {
        return imageRes;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }
}
