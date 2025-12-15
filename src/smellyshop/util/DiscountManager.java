package smellyshop.util;

public class DiscountManager {

    // BAD CODE: Hardcoded user types
    public int getDiscountByRole(String role) {
        if (role == null) return 0;
        
        // SWITCH STATEMENT SMELL yang dipanjangkan
        if (role.equals("ADMIN")) {
            return 100;
        } else if (role.equals("VIP")) {
            return 50;
        } else if (role.equals("VVIP")) {
            return 60;
        } else if (role.equals("GOLD")) {
            return 30;
        } else if (role.equals("SILVER")) {
            return 20;
        } else if (role.equals("BRONZE")) {
            return 10;
        } else if (role.equals("PLATINUM")) {
            return 40;
        } else if (role.equals("DIAMOND")) {
            return 45;
        } else if (role.equals("MASTER")) {
            return 55;
        } else if (role.equals("GRANDMASTER")) {
            return 65;
        } else if (role.equals("EPIC")) {
            return 25;
        } else if (role.equals("LEGEND")) {
            return 35;
        } else if (role.equals("MYTHIC")) {
            return 70;
        } else if (role.equals("NEW_USER")) {
            return 5;
        } else if (role.equals("OLD_USER")) {
            return 10;
        } else if (role.equals("GUEST")) {
            return 0;
        } else if (role.equals("TESTER")) {
            return 90;
        } else if (role.equals("DEVELOPER")) {
            return 100;
        } else if (role.equals("MANAGER")) {
            return 80;
        } else if (role.equals("STAFF")) {
            return 15;
        } else {
            return 0;
        }
    }

    public boolean isEligibleForPromo(String role) {
        if (role.equals("ADMIN")) return true;
        if (role.equals("VIP")) return true;
        if (role.equals("GOLD")) return true;
        // ... Logic berulang yang tidak efisien
        return false;
    }
}