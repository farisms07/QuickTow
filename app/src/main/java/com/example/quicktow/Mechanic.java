package com.example.quicktow;

public class Mechanic {

    private String name;
    private String shopName;
    private String phoneNumber;
    private String address;

    public Mechanic(String name, String shopName, String phoneNumber, String address) {
        this.name = name;
        this.shopName = shopName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getShopName() {
        return shopName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }
}
