package com.example.jastipgo.models;

public class Order {

    private final String itemName;
    private final String buyerName;
    private final int price;
    private String status;

    public Order(String itemName, String buyerName, int price, String status) {
        this.itemName = itemName;
        this.buyerName = buyerName;
        this.price = price;
        this.status = status;
    }

    public String getItemName() {
        return itemName;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public int getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
