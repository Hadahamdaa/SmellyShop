package smellyshop.controller;

import java.util.*;

public class ShopController {

    private Map<String, String> users = new HashMap<>();
    private String loggedInUser;
    private List<String> history = new ArrayList<>();

    public void login(String u, String p) {
        if (users.containsKey(u)) {
            if (users.get(u).equals(p)) {
                loggedInUser = u;
                System.out.println("Login success");
            } else {
                System.out.println("Wrong password");
            }
        } else {
            System.out.println("User not found");
        }
    }

    public void register(String u, String p) {
        if (users.containsKey(u)) {
            System.out.println("Already exists");
        } else {
            users.put(u, p);
            System.out.println("Register success");
        }
    }

    public void buy(String item, int qty) {
        if (loggedInUser == null) {
            System.out.println("Login first");
            return;
        }

        int price = 0;
        if (item.equals("BOOK")) price = 100;
        else if (item.equals("PEN")) price = 10;
        else if (item.equals("LAPTOP")) price = 1000;
        else price = 50;

        int total = price * qty;

        if (qty > 10) total -= 20;
        if (loggedInUser.equals("admin")) total = 0;

        String record = loggedInUser + " bought " + qty + " " + item + " for " + total;
        history.add(record);
        System.out.println(record);
    }
}
