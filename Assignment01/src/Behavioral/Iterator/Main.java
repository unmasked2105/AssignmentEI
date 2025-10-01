package Behavioral.Iterator;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem(new Item("Laptop", 50000));
        cart.addItem(new Item("Smartphone", 20000));
        cart.addItem(new Item("Headphones", 1500));
        cart.addItem(new Item("Mouse", 800));

        CartIterator iterator = cart.createIterator();

        double total = 0;
        System.out.println("Items in cart:");
        while (iterator.hasNext()) {
            Item item = iterator.next();
            System.out.println("- " + item.getName() + ": ₹" + item.getPrice());
            total += item.getPrice();
        }

        System.out.println("Total Price: ₹" + total);
    }
}
