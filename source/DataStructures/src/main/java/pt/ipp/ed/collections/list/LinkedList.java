package pt.ipp.ed.collections.list;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import pt.ipp.ed.collections.common.LinearNode;
import pt.ipp.ed.collections.exceptions.ElementNotFoundException;
import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.interfaces.ListADT;

/**
 * LinkedList represents a linked implementation of a list.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public abstract class LinkedList<T> implements ListADT<T> {

    protected LinearNode<T> head;
    protected LinearNode<T> tail;
    int count;
    protected int modCount;

    /**
     * Creates an empty list.
     */
    public LinkedList() {
        this.count = 0;
        this.head = null;
        this.tail = null;
        this.modCount = 0;
    }

    /**
     * Removes the first element in the list and returns a reference to it.
     * Throws an EmptyListException if the list is empty.
     *
     * @return
     */
    @Override
    public T removeFirst() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        LinearNode<T> result = head;
        head = head.getNext();
        if (head == null) {
            tail = null;
        }
        count--;
        modCount++;
        return result.getElement();
    }

    /**
     * Removes the last element in the list and returns a reference to it.
     * Throws an EmptyListException if the list is empty.
     */
    @Override
    public T removeLast() throws EmptyCollectionException {

        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }

        LinearNode<T> previous = null;
        LinearNode<T> current = head;

        while (current.getNext() != null) {
            previous = current;
            current = current.getNext();
        }

        LinearNode<T> result = tail;
        tail = previous;
        if (tail == null) {
            head = null;
        } else {
            tail.setNext(null);
        }
        count--;
        modCount++;
        return result.getElement();
    }

    /**
     * Removes the first instance of the specified element from this list and
     * returns it. Throws an EmptyCollectionException if the list is empty.
     * Throws a ElementNotFoundException if the specified element is not found
     * in the list.
     *
     * @param targetElement the element to be removed from the list
     * @return a reference to the removed element
     * @throws EmptyCollectionException if the list is empty
     * @throws ElementNotFoundException if the target element is not found
     */
    @Override
    public T remove(T targetElement)
            throws EmptyCollectionException, ElementNotFoundException {
        if (isEmpty()) {
            throw new EmptyCollectionException("LinkedList");
        }

        boolean found = false;
        LinearNode<T> previous = null;
        LinearNode<T> current = head;
        while (current != null && !found) {
            if (targetElement.equals(current.getElement())) {
                found = true;
            } else {
                previous = current;
                current = current.getNext();
            }
        }
        if (!found) {
            throw new ElementNotFoundException("LinkedList");
        }
        if (size() == 1) {
            head = tail = null;
        } else if (current.equals(head)) {
            head = current.getNext();
        } else if (current.equals(tail)) {
            tail = previous;
            tail.setNext(null);
        } else {
            previous.setNext(current.getNext());
        }
        count--;
        this.modCount++;
        return current.getElement();
    }

    /**
     *
     * Returns the first element of the list.
     *
     * @return
     */
    @Override
    public T first() throws EmptyCollectionException {

        if (this.isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        return this.head.getElement();
    }

    /**
     * Returns the last element of the list.
     *
     * @return
     */
    @Override
    public T last() throws EmptyCollectionException {

        if (this.isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        return this.tail.getElement();

    }

    /**
     * Finds the first instance of the specified element from the list if it is
     * found in the list and returns true. Returns false otherwise
     *
     * @param targetElement
     * @return
     * @throws EmptyCollectionException
     */
    @Override
    public boolean contains(T targetElement) throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        boolean found = false;
        Object result;

        LinearNode<T> current = head;

        while (current != null && !found) {
            if (targetElement.equals(current.getElement())) {
                found = true;
            } else {
                current = current.getNext();
            }
        }
        return found;
    }

    /**
     * Returns true if the list is empty and false otherwise.
     *
     */
    @Override
    public boolean isEmpty() {
        return this.head == null;
    }

    /**
     * Returns the number of elements in the list.
     */
    @Override
    public int size() {
        return this.count;
    }

    @Override
    public Iterator<T> iterator() {
        return new BasicIterator();
    }

    //Classe aninhada
    private class BasicIterator implements Iterator {

        private LinearNode current;
        private int expectedModCount;
        private boolean okToRemove;

        public BasicIterator() {
            this.current = head;//indicamos onde começa
            this.expectedModCount = modCount;
            this.okToRemove = false;
        }

        public T getCurrent() {
            return (T) this.current.getElement();
        }

        @Override
        public boolean hasNext() {
            if (this.expectedModCount != modCount) {
                throw new ConcurrentModificationException("Concorrência");
            }
            return (this.current != null);

        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }

            LinearNode currentNode = this.current;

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
                LinkedList.this.remove(temp);
            } catch (EmptyCollectionException ex) {
                System.out.println(ex.getMessage());
            } catch (ElementNotFoundException ex) {
                System.out.println(ex.getMessage());
            }

            this.okToRemove = false;

            this.expectedModCount = LinkedList.this.modCount;

        }

        @Override
        public String toString() {
            return "BasicIterator{" + "current=" + current.getElement() + ", expectedModCount=" + expectedModCount + ", okToRemove=" + okToRemove + '}';
        }

    }

    /**
     * Returns a string representation of the list.
     */
    @Override
    public String toString() {

        LinearNode<T> current = head;
        String result = "";

        while (current != null) {
            result = result + (current.getElement()).toString() + "\n";
            current = current.getNext();
        }

        return result;
    }

    /**
     * Call the recursive method.
     */
    public void printListRecursive() {
        printListRecursive(head);
    }

    /**
     * Prints all elements of a simply linked list.
     *
     * @param currentNode
     */
    private void printListRecursive(LinearNode<T> currentNode) {
        if (currentNode == null) {
            return;
        }

        System.out.print(currentNode.getElement() + " ");
        printListRecursive(currentNode.getNext());
    }

    /**
     * Call the recursive method.
     */
    public void printReverse() {
        printReverseRecursive(head);
    }

    /**
     * Prints the elements in reverse order.
     */
    private void printReverseRecursive(LinearNode<T> currentNode) {
        if (currentNode == null) {
            return;
        }

        printReverseRecursive(currentNode.getNext());
        System.out.print(currentNode.getElement() + " ");
    }

    public void replace(T existingElement, T newElement) {
        replaceInternal(existingElement, newElement, this.head);
    }

    private void replaceInternal(T existingElement, T newElement, LinearNode<T> current) {
        if (current == null) {
            return;
        }
        if (current.getElement().equals(existingElement)) {
            current.setElement(newElement);
        }
        replaceInternal(existingElement, newElement, current.getNext());
    }

    public LinearNode<T> getHead() {
        return head;
    }

    public void setHead(LinearNode<T> head) {
        this.head = head;
    }

    public LinearNode<T> getTail() {
        return tail;
    }

    public void setTail(LinearNode<T> tail) {
        this.tail = tail;
    }
    
}
