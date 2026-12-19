package com.example.jastipgo.models;

import java.util.ArrayList;

public class OrderData {

    public static final String WAITING = "Menunggu";
    public static final String BOUGHT = "Dibeli";
    public static final String SENT = "Dikirim";
    public static final String DONE = "Selesai";

    public static final String[] STATUS_FLOW = {WAITING, BOUGHT, SENT, DONE};

    private static ArrayList<Order> orders;

    public static ArrayList<Order> getOrders() {
        if (orders == null) {
            orders = new ArrayList<>();
            orders.add(new Order("Sepatu lari ukuran 42", "Rina", 850000, BOUGHT));
            orders.add(new Order("Kopi bubuk Toraja 250 g", "Dimas", 95000, WAITING));
            orders.add(new Order("Tas ransel 20 liter", "Sari", 420000, SENT));
        }
        return orders;
    }

    public static String getNextStatus(String status) {
        for (int i = 0; i < STATUS_FLOW.length - 1; i++) {
            if (STATUS_FLOW[i].equals(status)) {
                return STATUS_FLOW[i + 1];
            }
        }
        return null;
    }

    public static int countByStatus(String status) {
        int count = 0;
        for (Order order : getOrders()) {
            if (order.getStatus().equals(status)) {
                count++;
            }
        }
        return count;
    }

    public static int getTotalPrice() {
        int total = 0;
        for (Order order : getOrders()) {
            total = total + order.getPrice();
        }
        return total;
    }
}
