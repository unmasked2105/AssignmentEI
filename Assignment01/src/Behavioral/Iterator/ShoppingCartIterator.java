package Behavioral.Iterator;

import java.util.List;

public class ShoppingCartIterator implements CartIterator {
    private List<Item> items;
    private int position = 0;

    public ShoppingCartIterator(List<Item> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public Item next() {
        if (!hasNext()) return null;
        return items.get(position++);
    }
}
