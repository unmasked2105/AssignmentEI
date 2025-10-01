package Behavioral.Iterator;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart implements CartAggregate {
    private List<Item> items;

    public ShoppingCart() {
        items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return items;
    }

    @Override
    public CartIterator createIterator() {
        return new ShoppingCartIterator(items);
    }
}
