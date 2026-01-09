package pt.ipp.ed.collections.queue;

import org.junit.jupiter.api.Test;
import pt.ipp.ed.collections.exceptions.EmptyCollectionException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CircularArrayQueueTest {

    @Test
    void enqueue() {
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(queue.size(), 2);
    }

    @Test
    void dequeue() throws EmptyCollectionException {
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(queue.dequeue(), 1);
    }

    @Test
    void first() throws EmptyCollectionException {
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(queue.first(), 1);
    }

    @Test
    void isEmpty() {
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertFalse(queue.isEmpty());
    }

    @Test
    void size() {
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(queue.size(), 2);
    }

    @Test
    void testToString() {
        CircularArrayQueue<Integer> queue = new CircularArrayQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        System.out.println(queue.toString());
    }
}