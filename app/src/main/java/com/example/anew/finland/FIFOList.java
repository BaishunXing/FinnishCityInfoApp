package com.example.anew.finland;
import java.util.Iterator;
import java.util.LinkedList;

public class FIFOList<T> implements Iterable<T>{
    private LinkedList<T> list;

    public FIFOList() {
        list = new LinkedList<>();
    }
    public void add(T item) {
        list.addLast(item);
    }

    public T remove() {
        return list.removeFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    public void clear() {
        list.clear();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < list.size();
            }

            @Override
            public T next() {
                return list.get(currentIndex++);
            }
        };
    }
}