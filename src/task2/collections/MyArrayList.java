package task2.collections;


import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyArrayList<E> implements Iterable<E> {
    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
    }

    public boolean add(E element) {
        ensureCapacity(size + 1);
        elements[size++] = element;
        return true;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        rangeCheck(index);
        return (E) elements[index];
    }

    @SuppressWarnings("unchecked")
    public E remove(int index) {
        rangeCheck(index);
        E old = (E) elements[index];
        int tail = size - index - 1;
        if (tail > 0) {
            System.arraycopy(elements, index + 1, elements, index, tail);
        }
        elements[--size] = null;
        return old;
    }

    public void addAll(Collection<? extends E> c) {
        if (c == null || c.isEmpty()) return;
        ensureCapacity(size + c.size());
        for (E e : c) {
            elements[size++] = e;
        }
    }

    public int size() {
        return size;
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
    public Iterator<E> iterator() {
        return new Iterator<>() {
            int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public E next() {
                if (cursor >= size) throw new NoSuchElementException();
                return (E) elements[cursor++];
            }
        };
    }

    @Override
    public String toString() {
        Object[] view = Arrays.copyOf(elements, size);
        return Arrays.toString(view);
    }
}