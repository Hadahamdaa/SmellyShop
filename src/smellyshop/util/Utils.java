package smellyshop.util;

public class Utils {

    public static boolean empty(String s) {
        if (s == null) return true;
        if (s.equals("")) return true;
        return false;
    }

    public static int random() {
        int r = (int)(Math.random() * 10);
        if (r > 5) return 2;
        else return 1;
    }
}
