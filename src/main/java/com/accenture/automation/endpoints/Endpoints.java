package com.accenture.automation.endpoints;

public class Endpoints {

    private Endpoints() {
    }

    // Authentication
    public static final String LOGIN = "/api/auth/login";
    public static final String REGISTER = "/api/auth/register";
    public static final String LOGOUT = "/api/auth/logout";
    public static final String CURRENT_USER = "/api/auth/me";

    // Products
    public static final String PRODUCTS = "/api/products";
    public static final String PRODUCT_BY_ID = "/api/products/{id}";

    // Users
    public static final String USERS = "/api/users";
    public static final String USER_BY_ID = "/api/users/{id}";

    // Orders
    public static final String ORDERS = "/api/orders";
    public static final String ORDER_BY_ID = "/api/orders/{id}";
    public static final String CANCEL_ORDER = "/api/orders/{id}/cancel";
}