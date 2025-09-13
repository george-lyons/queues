package org.example;

import java.lang.reflect.Array;

/**
 * Blocking queue Java
 *
 * Add
 * Remove
 *
 * Array []
 * Add()
 * - if full - wait
 * - When poll() then will notify()
 *
 * Remove()
 * - if empty then wait
 * - When add then notify()
 */
public class BlockingStackArray<T> {
    private final int capacity;
    private int currentIndex = 0; //next free slot
    private final T[] array;

    public BlockingStackArray(int capacity, Class<?> clazz) {
        this.capacity = capacity;
        this.array = (T[]) Array.newInstance(clazz, capacity);
    }

    public synchronized void add(T value) throws InterruptedException {
        while(currentIndex == (capacity)) {
            //wait()
            wait();
        }
        array [currentIndex++] = value;
        notifyAll();
    }

    public synchronized T poll() throws InterruptedException {
        while(currentIndex == 0) {
            //wait
            wait();
        }
        T value = array[--currentIndex];
        notifyAll();
        return value;
    }

}
