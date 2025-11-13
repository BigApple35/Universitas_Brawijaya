import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, Item> inventory = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();

        String b = sc.nextLine();
        System.out.println(a);
        System.out.println(b);
    }

    private static void addItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter amount: ");
        int amount = getIntInput();

        System.out.print("Enter price: ");
        double price = getDoubleInput();

        if (inventory.containsKey(name)) {
            Item item = inventory.get(name);
            item.amount += amount; // update amount
            item.price = price;    // update price
        } else {
            inventory.put(name, new Item(name, amount, price));
        }
        System.out.println("Item added/updated!");
    }

    private static void viewItems() {
        if (inventory.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }
        System.out.println("\n--- Inventory List ---");
        for (Item item : inventory.values()) {
            System.out.println(item);
        }
    }

    private static void takeOutItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine().trim();

        if (!inventory.containsKey(name)) {
            System.out.println("Item not found!");
            return;
        }

        Item item = inventory.get(name);

        System.out.print("Enter amount to take out: ");
        int amount = getIntInput();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        if (amount > item.amount) {
            System.out.println("Not enough stock. Available: " + item.amount);
        } else {
            item.amount -= amount;
            System.out.println("Taken out " + amount + " " + item.name + ".");
            if (item.amount == 0) {
                inventory.remove(name);
                System.out.println("Item " + name + " is now out of stock and removed.");
            }
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}