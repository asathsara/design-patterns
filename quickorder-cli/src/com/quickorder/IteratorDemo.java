package com.quickorder;

interface SimpleIterator {
    boolean hasNext();
    Object next();
}

interface SimpleContainer { SimpleIterator getIterator(); }

class CartRepository implements SimpleContainer {
    private String[] items = {"Java Book", "Gel Pen", "Exam Pad"};

    public SimpleIterator getIterator() {
        return new SimpleIterator() {
            int index = 0;
            public boolean hasNext() { return index < items.length; }
            public Object next() { return hasNext() ? items[index++] : null; }
        };
    }
}

public class IteratorDemo {
    public static void main(String[] args) {
        CartRepository repo = new CartRepository();
        SimpleIterator it = repo.getIterator();
        System.out.println("[Iterator] Traversing items:");
        while(it.hasNext()) {
            System.out.println("- " + it.next());
        }
    }
}
