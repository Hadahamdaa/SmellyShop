package smellyshop.order;

public class OrderProcessor {

    public int calculate(String item, int qty, String role) {
        int base = 0;
        if (item.equals("A")) base = 5;
        else if (item.equals("B")) base = 15;
        else if (item.equals("C")) base = 25;
        else base = 1;

        int total = base * qty;

        if (qty > 5) total -= 3;
        if (role.equals("VIP")) total /= 2;

        return total;
    }
}
