package com.example.jastipgo.utils;

public class SessionManager {

    public static final String STATUS_ADMIN = "Admin";

    private static String username;
    private static String status;

    public static void login(String newUsername, String newStatus) {
        username = newUsername;
        status = newStatus;
    }

    public static void logout() {
        username = null;
        status = null;
    }

    public static boolean isLoggedIn() {
        return username != null;
    }

    public static boolean isAdmin() {
        return STATUS_ADMIN.equals(status);
    }

    public static String getUsername() {
        return username;
    }

    public static String getStatus() {
        return status;
    }
}
