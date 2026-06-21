package onlineOrderSystem;
import java.util.*;

public class Main {
    public static double computeBill(order[] orders) {
        double total = 0;
        for (order o : orders) {
            total += o.computeTotal();
        }
        return total;
    }
    public static void printReceipt(order[] orders) {
        System.out.println("\n--- RECEIPT ---");
        for (order o : orders) {
            System.out.println(o.getName() + " → " + o.computeTotal());
        }
    }
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of orders: ");
        int numOrders = scanner.nextInt();
        scanner.nextLine();

        order[] orders = new order[numOrders];

        for (int i = 0; i < numOrders; i++) {

            System.out.println("\nOrder " + (i + 1));
            System.out.print("Type (1-Food, 2-Drink): ");
            int type = scanner.nextInt();
            scanner.nextLine(); 

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Price: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); 

            if (type == 1) {
                System.out.print("Quantity: ");
                int quantity = scanner.nextInt();
                scanner.nextLine(); 
                orders[i] = new foodOrder(i + 1, name, price, quantity);

            } else if (type == 2) {
                System.out.print("Size (1-Small, 2-Medium, 3-Large): ");
                int size = scanner.nextInt();
                scanner.nextLine(); 
                orders[i] = new DrinkOrder(i + 1, name, price, size);
            }
        }
        System.out.println();
        for (order o : orders) {
            o.displayOrder();
            System.out.println();
        }
        printReceipt(orders);
        System.out.println("\nTOTAL BILL: " + computeBill(orders));
        scanner.close();
    }
}