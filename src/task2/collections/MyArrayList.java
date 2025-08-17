package task2.collections;

import java.util.*;

public class MyArrayList<T> implements Iterable<T> {
    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
    }

    public boolean add(T element) {
        ensureCapacity(size + 1);
        elements[size++] = element;
        return true;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        rangeCheck(index);
        return (T) elements[index];
    }

    @SuppressWarnings("unchecked")
    public T remove(int index) {
        rangeCheck(index);
        T old = (T) elements[index];
        int tail = size - index - 1;
        if (tail > 0) {
            System.arraycopy(elements, index + 1, elements, index, tail);
        }
        elements[--size] = null;
        return old;
    }

    public boolean addAll(Collection<? extends T> c) {
        if (c == null || c.isEmpty()) return false;
        ensureCapacity(size + c.size());
        for (T e : c) {
            elements[size++] = e;
        }
        return true;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= elements.length) return;
        int oldCap = elements.length;
        int newCap = oldCap + (oldCap >> 1) + 1;
        if (newCap < minCapacity) newCap = minCapacity;
        elements = Arrays.copyOf(elements, newCap);
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public T next() {
                if (cursor >= size) throw new NoSuchElementException();
                return (T) elements[cursor++];
            }
        };
    }

    @Override
    public String toString() {
        Object[] view = Arrays.copyOf(elements, size);
        return Arrays.toString(view);
    }
}