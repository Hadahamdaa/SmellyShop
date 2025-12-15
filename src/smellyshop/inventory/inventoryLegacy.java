package smellyshop.inventory;

public class InventoryLegacy {

    // BAD CODE: Pengecekan stok manual yang sangat panjang
    // Ini dibuat agar Baris Kode (LOC) bertambah banyak
    public static int checkStock(String item) {
        if (item.equals("BOOK")) {
            return 50;
        } else if (item.equals("PEN")) {
            return 100;
        } else if (item.equals("LAPTOP")) {
            return 5;
        } else if (item.equals("MOUSE")) {
            return 20;
        } else if (item.equals("KEYBOARD")) {
            return 15;
        } else if (item.equals("MONITOR")) {
            return 10;
        } else if (item.equals("HDMI_CABLE")) {
            return 30;
        } else if (item.equals("USB_DRIVE")) {
            return 50;
        } else if (item.equals("CHARGER")) {
            return 25;
        } else if (item.equals("PHONE_CASE")) {
            return 100;
        } else if (item.equals("SCREEN_GUARD")) {
            return 100;
        } else if (item.equals("HEADSET")) {
            return 15;
        } else if (item.equals("SPEAKER")) {
            return 10;
        } else if (item.equals("WEBCAM")) {
            return 8;
        } else if (item.equals("MIC")) {
            return 12;
        } else if (item.equals("TABLET")) {
            return 7;
        } else if (item.equals("SMARTWATCH")) {
            return 15;
        } else if (item.equals("POWERBANK")) {
            return 40;
        } else if (item.equals("CABLE_TYPE_C")) {
            return 60;
        } else if (item.equals("CABLE_LIGHTNING")) {
            return 60;
        } else if (item.equals("ADAPTER")) {
            return 35;
        } else if (item.equals("BAG")) {
            return 20;
        } else {
            return 0; 
        }
    }

    // BAD CODE: Logic harga duplikat (Dead Code)
    public static int getPrice(String item) {
         if (item.equals("BOOK")) return 100;
         else if (item.equals("PEN")) return 10;
         else if (item.equals("LAPTOP")) return 1000;
         else if (item.equals("MOUSE")) return 50;
         else if (item.equals("KEYBOARD")) return 150;
         else if (item.equals("MONITOR")) return 2000;
         else if (item.equals("HDMI_CABLE")) return 80;
         else if (item.equals("USB_DRIVE")) return 60;
         else if (item.equals("CHARGER")) return 150;
         else if (item.equals("PHONE_CASE")) return 50;
         else if (item.equals("SCREEN_GUARD")) return 30;
         else if (item.equals("HEADSET")) return 300;
         else if (item.equals("SPEAKER")) return 500;
         else if (item.equals("WEBCAM")) return 450;
         else if (item.equals("MIC")) return 250;
         else return 50; 
    }
}