package org.example;

import java.lang.reflect.Array;

/**
 * head → index of the next element to consume (read).
 * tail → index of the next slot to produce (write).
 *
 * The buffer has fixed capacity N, and indices wrap around ((index + 1) % N).
 *
 * Queue empty
 * head == tail  &&  count == 0
 *
 * Queue full
 * Head == tail && count = N
 *
 *
 * Why count Helps
 *
 * If you track a separate count, the logic is unambiguous:
 * 	•	count == 0 → empty.
 * 	•	count == capacity → full.
 * 	•	Otherwise, partially filled.
 *
 * If you don’t track count, then:
 * 	•	head == tail means either empty or full, so you must disambiguate (commonly by reserving one slot and never letting tail “catch” head).
 *
 *
 *
 * •	Empty → head == tail && count == 0
 * 	•	Full → head == tail && count == capacity (or (tail+1) % N == head if no count)
 */
public class SpscQueue<T> {
    private final int capacity;
    private final T[] array;
    private volatile int head = 0;
    private volatile int tail = 0;

    public SpscQueue(int capacity, Class<?> clazz) {
        if (capacity <= 1) throw new IllegalArgumentException("capacity must be > 1");
        this.capacity = capacity;
        this.array = (T[]) Array.newInstance(clazz, capacity);
    }

    /** Non-blocking: returns false if full. Producer-only thread calls this. */
    public boolean offer(T value) {
       int t = tail;
       final int next = (t + 1) % capacity;
       if(next == head) {
           return false;
       }
       array[t] = value;
       tail = next;
       return true;
    }

    public T poll()  {
        int h = head;
        if(h == tail) {
            return null;
        }
        T val = array[h];
        head = (h + 1) % capacity;
        return val;
    }


    public boolean isEmpty() { return head == tail; }
    public boolean isFull()  { return ((tail + 1) % capacity) == head; }


}
