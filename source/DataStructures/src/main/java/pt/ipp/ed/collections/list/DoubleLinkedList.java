package pt.ipp.ed.collections.list;

import java.util.Iterator;
import pt.ipp.ed.collections.common.DoubleNode;
import pt.ipp.ed.collections.exceptions.*;
import pt.ipp.ed.collections.interfaces.ListADT;

/**
 * DoubleLinkedList represents an doubly linked implementation of a list.
 * The front of the list is kept by front. The rear by rear.
 * This class will be extended to create a specific kind of list.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public abstract class DoubleLinkedList<T> implements ListADT<T> {

    protected DoubleNode<T> front;
    protected DoubleNode<T> rear;
    protected int count;
    protected int modCount;

    /**
     * Creates an empty list using the default capacity.
     */
    public DoubleLinkedList() {
        rear = null;
        front = null;
        count = 0;
        //this.modCount = 0;
    }

    /**
     * Removes and returns the first element in the list.
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("list");
        }
        T result = front.getElement();
        front = front.getNext();

        if (front == null) {
            rear = null;
        } else {
            front.setPrevious(null);
        }
        count--;
        modCount++;

        return result;
    }

    /**
     * Removes and returns the last element in the list.
     */
    @Override
    public T removeLast() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("list");
        }

        T result = rear.getElement();
        rear = rear.getPrevious();

        if (rear == null) {
            front = null;
        } else {
            rear.setNext(null);
        }
        count--;
        modCount++;

        return result;
    }

    /**
     * Removes and returns the specified element.
     */
    @Override
    public T remove(T element) {
        T result;
        DoubleNode<T> nodeptr = find(element);

        if (nodeptr == null) {
            throw new ElementNotFoundException("list");
        }

        result = nodeptr.getElement();

        // check to see if front or rear
        if (nodeptr == front) {
            result = this.removeFirst();
        } else if (nodeptr == rear) {
            result = this.removeLast();
        } else {
            nodeptr.getNext().setPrevious(nodeptr.getPrevious());
            nodeptr.getPrevious().setNext(nodeptr.getNext());
            count--;
            modCount++;
        }
        return result;
    }

    /**
     * Returns a reference to the element at the front of the list.
     */
    @Override
    public T first() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("list");
        }
        return front.getElement();
    }

    /**
     * Returns a reference to the element at the rear of the list.
     */
    @Override
    public T last() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("list");
        }
        return rear.getElement();
    }

    /**
     * Returns true if this list contains the specified element.
     */
    @Override
    public boolean contains(T target) {
        return (find(target) != null);
    }

    /**
     * Returns true if this list is empty and false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    /**
     * Returns the number of elements currently in this list.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     * Returns a reference to the specified element, or null if it is not found.
     */
    private DoubleNode<T> find(T target) {
        boolean found = false;
        DoubleNode<T> traverse = front;
        DoubleNode<T> result = null;

        if (!isEmpty()) {
            while (!found && traverse != null) {
                if (target.equals(traverse.getElement())) {
                    found = true;
                } else {
                    traverse = traverse.getNext();
                }
            }
        }

        if (found) {
            result = traverse;
        }
        return result;
    }

    public void clear() {
        this.count = 0;
        this.front = new DoubleNode<>();
        this.rear = new DoubleNode<>();

        this.front.setNext(this.rear);
        this.rear.setPrevious(this.front);
    }

    /**
     * Returns an iterator for the elements in this list.
     *
     * @return an iterator over the elements in this list
     */
    @Override
    public Iterator<T> iterator() {
        return new BasicIterator();
    }

    // Classe aninhada
    private class BasicIterator implements Iterator {

        private DoubleNode current;
        private int expectedModCount;
        private boolean okToRemove;

        public BasicIterator() {
            this.current = front;//indicamos onde começa

            // Copiar a variavel modCout para a variavel local expectedModCount
            this.expectedModCount = modCount;

            this.okToRemove = false;
        }

        public T getCurrent() {
            return (T) this.current.getElement();
        }

        @Override
        public boolean hasNext() {
            return (this.current != null);
        }

        @Override
        public T next() {
            // Verificar se exite modificações concorrentes
            if (this.expectedModCount != modCount) {
                throw new java.util.ConcurrentModificationException();
            }

            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }

            DoubleNode currentNode = this.current;

            this.current = currentNode.getNext();

            this.okToRemove = true;

            return (T) currentNode.getElement();

        }

        @Override
        public void remove() {
            if (this.expectedModCount != modCount) {
                throw new java.util.ConcurrentModificationException();
            }

            if (!this.okToRemove) {
                throw new IllegalStateException();
            }

            T temp = (T) this.current.getElement();

            try {
                DoubleLinkedList.this.remove(temp);
            } catch (EmptyCollectionException ex) {
                System.out.println(ex.getMessage());
            } catch (ElementNotFoundException ex) {
                System.out.println(ex.getMessage());
            }

            this.okToRemove = false;

            this.expectedModCount = DoubleLinkedList.this.modCount;

        }

        @Override
        public String toString() {
            return "BasicIterator{" + "current=" + current.getElement() + ", expectedModCount=" + expectedModCount + ", okToRemove=" + okToRemove + '}';
        }

    }

    // Returns a string representation of this list. 
    @Override
    public String toString() {
        String result = "";
        DoubleNode<T> traverse = front;

        while (traverse != null) {
            result = result + (traverse.getElement()).toString() + "\n";
            traverse = traverse.getNext();
        }
        return result;
    }

    /**
     * Call the recursive method.
     */
    public void printListFromFront() {
        printListRecursiveFront(front);
    }

    /**
     * Print all elements in the double linked list from the front.
     *
     * @param current
     */
    private void printListRecursiveFront(DoubleNode<T> current) {
        if (current == null) {
            return;
        } else {
            System.out.println(current.getElement());
            printListRecursiveFront(current.getNext());
        }
    }

    /**
     * Call the recursive method.
     */
    public void printListFromRear() {
        printListRecursiveRear(rear);
    }

    /**
     * Print all elements in the double linked list from the rear.
     *
     * @param current
     */
    private void printListRecursiveRear(DoubleNode<T> current) {
        if (current == null) {
            return;
        } else {
            System.out.println(current.getElement());
            printListRecursiveRear(current.getPrevious());
        }

    }

    public T[] reverse() {
        T[] data = (T[]) (new Object[this.count]);

        this.fillDataArrayReverse(data, 0, this.rear);

        return data;
    }

    private void fillDataArrayReverse(T[] data, int index, DoubleNode<T> current) {
        if (current == null) {
            return;
        }
        
        data[index] = current.getElement();
        fillDataArrayReverse(data, index + 1, current.getPrevious());
    }

}
