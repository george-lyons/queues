package org.example;

import java.lang.reflect.Array;


/**
 * circular queue is a concept I must get
 * do it myself
 * can also use locks
 * @param <T>
 */
public class BlockingQueueArray<T> {
    private final int capacity;
    private final T[] array;
    private int head;
    private int tail;
    private int size;

    public BlockingQueueArray(int capacity, Class<?> clazz) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.capacity = capacity;
        this.array = (T[]) Array.newInstance(clazz, capacity);
    }

    public synchronized void add(T value) throws InterruptedException {
       while(size == capacity) {
           wait();
       }
       array[tail] = value;
       tail = (tail + 1) % capacity;
       size++;
       notifyAll();
    }

    public synchronized T poll() throws InterruptedException {
        while(size == 0) {
            wait();
        }
        T value = array[head];
        array[head] = null;
        head = (head + 1) % capacity;
        size--;
        notifyAll();
        return value;
    }
}
