package smellyshop.controller;

import java.util.*;
import smellyshop.util.ReportGenerator; 

public class ShopController {

    private Map<String, String> users = new HashMap<>();
    private String loggedInUser;
    private List<String> history = new ArrayList<>();
    // Menambah coupling ke class sampah ReportGenerator
    private ReportGenerator reportGen = new ReportGenerator(); 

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

    // LONG METHOD: Logika if-else ini sengaja dibuat panjang
    public void buy(String item, int qty) {
        if (loggedInUser == null) {
            System.out.println("Login first");
            return;
        }

        int price = 0;
        
        // DAFTAR ITEM HARDCODED (Untuk menuhin kuota 300 baris)
        if (item.equals("BOOK")) price = 100;
        else if (item.equals("PEN")) price = 10;
        else if (item.equals("LAPTOP")) price = 1000;
        else if (item.equals("MOUSE")) price = 50;
        else if (item.equals("KEYBOARD")) price = 150;
        else if (item.equals("MONITOR")) price = 2000;
        else if (item.equals("HDMI_CABLE")) price = 80;
        else if (item.equals("USB_DRIVE")) price = 60;
        else if (item.equals("CHARGER")) price = 150;
        else if (item.equals("PHONE_CASE")) price = 50;
        else if (item.equals("SCREEN_GUARD")) price = 30;
        else if (item.equals("HEADSET")) price = 300;
        else if (item.equals("SPEAKER")) price = 500;
        else if (item.equals("WEBCAM")) price = 450;
        else if (item.equals("MIC")) price = 250;
        else if (item.equals("TABLET")) price = 3000;
        else if (item.equals("SMARTWATCH")) price = 1500;
        else if (item.equals("POWERBANK")) price = 200;
        else if (item.equals("CABLE_TYPE_C")) price = 50;
        else if (item.equals("CABLE_LIGHTNING")) price = 150;
        else price = 50;

        int total = price * qty;

        if (qty > 10) total -= 20;
        if (loggedInUser.equals("admin")) total = 0;

        String record = loggedInUser + " bought " + qty + " " + item + " for " + total;
        history.add(record);
        
        // Panggil class sampah tadi biar kelihatan dipakai
        reportGen.printTransaction(record); 
    }
}