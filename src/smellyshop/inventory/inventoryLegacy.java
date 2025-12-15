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
        // TAMBAHAN BIAR TEMBUS 300 BARIS
        } else if (item.equals("GAMING_CHAIR")) {
            return 5;
        } else if (item.equals("GAMING_TABLE")) {
            return 5;
        } else if (item.equals("MECHANICAL_KEYBOARD")) {
            return 15;
        } else if (item.equals("WIRELESS_MOUSE")) {
            return 20;
        } else if (item.equals("MOUSEPAD_XL")) {
            return 50;
        } else if (item.equals("WEBCAM_HD")) {
            return 10;
        } else if (item.equals("WEBCAM_4K")) {
            return 5;
        } else if (item.equals("MICROPHONE_USB")) {
            return 15;
        } else if (item.equals("HEADPHONE_STAND")) {
            return 30;
        } else if (item.equals("USB_HUB")) {
            return 40;
        } else if (item.equals("EXTERNAL_HDD")) {
            return 20;
        } else if (item.equals("EXTERNAL_SSD")) {
            return 20;
        } else if (item.equals("WIFI_ADAPTER")) {
            return 25;
        } else if (item.equals("BLUETOOTH_DONGLE")) {
            return 50;
        } else if (item.equals("LAPTOP_STAND")) {
            return 15;
        } else if (item.equals("SCREEN_CLEANER")) {
            return 100;
        } else if (item.equals("CABLE_ORGANIZER")) {
            return 100;
        } else if (item.equals("THERMAL_PASTE")) {
            return 50;
        } else if (item.equals("CPU_FAN")) {
            return 10;
        } else if (item.equals("CASE_FAN")) {
            return 20;
        } else if (item.equals("RGB_STRIP")) {
            return 30;
        } else if (item.equals("MONITOR_ARM")) {
            return 5;
        } else {
            return 0; 
        }
    }

 
    public static int getPrice(String item) {
        if (item == null) return 0;

        if (item.equals("BOOK")) {
            return 100;
        } else if (item.equals("PEN")) {
            return 10;
        } else if (item.equals("LAPTOP")) {
            return 1000;
        } else if (item.equals("MOUSE")) {
            return 50;
        } else if (item.equals("KEYBOARD")) {
            return 150;
        } else if (item.equals("MONITOR")) {
            return 2000;
        } else if (item.equals("HDMI_CABLE")) {
            return 80;
        } else if (item.equals("USB_DRIVE")) {
            return 60;
        } else if (item.equals("CHARGER")) {
            return 150;
        } else if (item.equals("PHONE_CASE")) {
            return 50;
        } else if (item.equals("SCREEN_GUARD")) {
            return 30;
        } else if (item.equals("HEADSET")) {
            return 300;
        } else if (item.equals("SPEAKER")) {
            return 500;
        } else if (item.equals("WEBCAM")) {
            return 450;
        } else if (item.equals("MIC")) {
            return 250;
        } else if (item.equals("TABLET")) {
            return 3000;
        } else if (item.equals("SMARTWATCH")) {
            return 1500;
        } else if (item.equals("POWERBANK")) {
            return 200;
        } else if (item.equals("CABLE_TYPE_C")) {
            return 50;
        } else if (item.equals("CABLE_LIGHTNING")) {
            return 150;
        } else if (item.equals("ADAPTER")) {
            return 75;
        } else if (item.equals("BAG")) {
            return 250;
        } else if (item.equals("GAMING_CHAIR")) {
            return 2500;
        } else if (item.equals("GAMING_TABLE")) {
            return 1800;
        } else if (item.equals("MECHANICAL_KEYBOARD")) {
            return 800;
        } else if (item.equals("WIRELESS_MOUSE")) {
            return 400;
        } else if (item.equals("MOUSEPAD_XL")) {
            return 150;
        } else if (item.equals("WEBCAM_HD")) {
            return 600;
        } else if (item.equals("WEBCAM_4K")) {
            return 1200;
        } else if (item.equals("MICROPHONE_USB")) {
            return 550;
        } else if (item.equals("HEADPHONE_STAND")) {
            return 100;
        } else if (item.equals("USB_HUB")) {
            return 120;
        } else if (item.equals("EXTERNAL_HDD")) {
            return 900;
        } else if (item.equals("EXTERNAL_SSD")) {
            return 1500;
        } else if (item.equals("WIFI_ADAPTER")) {
            return 200;
        } else if (item.equals("BLUETOOTH_DONGLE")) {
            return 80;
        } else if (item.equals("LAPTOP_STAND")) {
            return 300;
        } else if (item.equals("SCREEN_CLEANER")) {
            return 50;
        } else if (item.equals("CABLE_ORGANIZER")) {
            return 25;
        } else if (item.equals("THERMAL_PASTE")) {
            return 150;
        } else if (item.equals("CPU_FAN")) {
            return 250;
        } else if (item.equals("CASE_FAN")) {
            return 100;
        } else if (item.equals("RGB_STRIP")) {
            return 120;
        } else if (item.equals("MONITOR_ARM")) {
            return 700;
        } else {
            return 0; // Item not found
        }
    }