import java.util.HashMap;
import java.util.Scanner;

class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

public class Pract3A_ShoppingCart {
    public static void main(String[] args) {
        HashMap<String, Integer> cart = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter item name: ");
            String item = sc.nextLine();
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                if (quantity < 0) throw new InvalidQuantityException("Quantity cannot be negative!");
                cart.put(item, cart.getOrDefault(item, 0) + quantity);
            } catch (InvalidQuantityException e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Add more items? (yes/no): ");
            choice = sc.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nFinal Cart Contents:");
        cart.forEach((k, v) -> System.out.println(k + " : " + v));
        sc.close();
    }
}
