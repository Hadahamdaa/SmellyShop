package smellyshop.main;
import smellyshop.util.DiscountManager;
import java.util.Scanner;
import smellyshop.controller.ShopController;

public class MainApp {

    public static void main(String[] args) {
        
        DiscountManager discMgr = new DiscountManager(); // Instansiasi sampah
        System.out.println("Loading promo for: " + discMgr.getDiscountByRole("GOLD") + "% off");
        Scanner scanner = new Scanner(System.in);
        ShopController controller = new ShopController();

        boolean running = true;
        System.out.println("Welcome to SmellyShop");

        while (running) {
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Buy Item");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Username: ");
                String u = scanner.nextLine();
                System.out.print("Password: ");
                String p = scanner.nextLine();
                controller.login(u, p);
            } else if (choice == 2) {
                System.out.print("Username: ");
                String u = scanner.nextLine();
                System.out.print("Password: ");
                String p = scanner.nextLine();
                controller.register(u, p);
            } else if (choice == 3) {
                System.out.print("Item: ");
                String item = scanner.nextLine();
                System.out.print("Qty: ");
                int q = scanner.nextInt();
                scanner.nextLine();
                controller.buy(item, q);
            } else if (choice == 4) {
                running = false;
            } else {
                System.out.println("Invalid");
            }
        }
    }
}
