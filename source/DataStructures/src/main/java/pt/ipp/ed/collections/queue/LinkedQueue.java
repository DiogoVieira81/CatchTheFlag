package pt.ipp.ed.collections.queue;

import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.interfaces.QueueADT;
import pt.ipp.ed.collections.common.LinearNode;

/**
 * LinkedQueue represents a linked implementation of a queue.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 31/10/2023
 */
public class LinkedQueue<T> implements QueueADT<T> {

    private LinearNode<T> front;
    private LinearNode<T> rear;
    private int count;

    /**
     * Creates an empty queue.
     */
    public LinkedQueue() {
        front = null;
        rear = null;
        count = 0;
    }

    /**
     * Adds one element to the rear of this queue.
     *
     * @param newValue the new node value to add to the end of this queue
     */
    @Override
    public void enqueue(T newValue) {
        LinearNode<T> refNewNode = new LinearNode<>(newValue);
        if (isEmpty()) {
            this.front = refNewNode;
        } else {
            //o ultimo vai ter um proximo que é o novoElemento ou seja a referencia do novo nó
            this.rear.setNext(refNewNode);
        }
        this.rear = refNewNode;
        this.count++;
    }

    /**
     * Removes the element at the front of this queue and returns a reference to
     * it. Throws an EmptyCollectionException if the queue is empty.
     *
     * @return the element at the front of this queue
     * @throws EmptyCollectionException if an empty collection exception occurs
     */
    @Override
    public T dequeue() throws EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("queue");
        }
        T removed = this.front.getElement();//guardamos o elemento que vamos remover
        this.front = this.front.getNext();// alteramos o apontador para o proximo
        this.count--;
        return removed;
    }

    /**
     * Returns without removing the element at the front of this queue. The
     * element is not removed from the queue. Throws an EmptyCollectionException
     * if the queue is empty.
     *
     * @return the first element in this queue
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("queue");
        }
        return front.getElement();
    }

    /**
     * Returns true if this queue contains no elements.
     *
     * @return true if this queue is empty
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements in this queue.
     *
     * @return the integer representation of the size of this queue
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns a string representation of this queue.
     */
    @Override
    public String toString() {
        String result = "";
        LinearNode<T> current = front;

        while (current != null) {
            result = result + (current.getElement()).toString() + " ";
            current = current.getNext();
        }

        return result;
    }
}


