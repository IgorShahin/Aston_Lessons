package task2.collections;

public class MyHashSet<T> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Node<T>[] table;
    private int size;
    private int mask;
    private int threshold;

    @SuppressWarnings("unchecked")
    public MyHashSet() {
        int capacity = INITIAL_CAPACITY;
        this.table = (Node<T>[]) new Node[capacity];
        this.mask = capacity - 1;
        this.threshold = (int) (capacity * LOAD_FACTOR);
        this.size = 0;
    }

    public boolean add(T element) {
        if (element == null) return false;

        if (size + 1 > threshold) {
            resize();
        }

        int idx = index(element);
        for (Node<T> n = table[idx]; n != null; n = n.next) {
            if (n.value.equals(element)) {
                return false;
            }
        }
        table[idx] = new Node<>(element, table[idx]);
        size++;
        return true;
    }

    public boolean remove(T element) {
        if (element == null) return false;

        int idx = index(element);
        Node<T> cur = table[idx], prev = null;
        while (cur != null) {
            if (cur.value.equals(element)) {
                if (prev == null) table[idx] = cur.next;
                else prev.next = cur.next;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    private int index(Object key) {
        int h = key.hashCode();
        h ^= (h >>> 16);
        return h & mask;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<T>[] old = table;
        int newCap = old.length << 1;
        Node<T>[] nt = (Node<T>[]) new Node[newCap];
        int newMask = newCap - 1;

        for (Node<T> head : old) {
            for (Node<T> n = head; n != null; ) {
                Node<T> next = n.next;
                int h = n.value.hashCode();
                h ^= (h >>> 16);
                int idx = h & newMask;
                n.next = nt[idx];
                nt[idx] = n;
                n = next;
            }
        }

        table = nt;
        mask = newMask;
        threshold = (int) (newCap * LOAD_FACTOR);
    }

    private static final class Node<T> {
        final T value;
        Node<T> next;

        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }
}