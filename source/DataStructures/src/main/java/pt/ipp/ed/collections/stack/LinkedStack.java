package pt.ipp.ed.collections.stack;

import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.interfaces.StackADT;
import pt.ipp.ed.collections.common.LinearNode;

/**
 * LinkedStack defines the class to implement a Stack using an Linked List.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 17/10/2023
 */
public class LinkedStack<T> implements StackADT<T> {

    private LinearNode<T> top;
    private int count;

    public LinkedStack() {
        this.count = 0;
        this.top = null;

    }

    /**
     * Adds the specified element to the top of this stack.
     *
     * @param element
     */
    @Override
    public void push(T element) {//element é o newValue
        LinearNode<T> refNewNode = new LinearNode<>(element);

        refNewNode.setNext(top);
        top = refNewNode;
        count++;
    }

    /**
     * Removes the element at the top of this stack and returns a reference to
     * it. Throws an EmptyStackException if the stack is empty.
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack");
        }

        T result = top.getElement();
        top = top.getNext();
        count--;

        return result;
    }

    /**
     * Returns a reference to the element at the top of this stack. The element
     * is not removed from the stack. Throws an EmptyStackException if the stack
     * is empty.
     *
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack");
        }
        return top.getElement();
    }

    /**
     * Returns true if this stack is empty and false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return (count == 0);
    }
    /**
     * Returns the number of elements in the stack.
     */
    @Override
    public int size() {
        return count;
    }

    /**
     *  Returns a string representation of this stack. 
     */
    @Override
    public String toString() {
        {
            int i = 0;
            String result = "[";
            LinearNode<T> current = top;

            while (current != null) {

                if (i < size() - 1) {
                    result = result + (current.getElement()).toString() + " ";
                    i++;
                } else {
                    result = result + (current.getElement()).toString();
                }
                current = current.getNext();
            }
            return result + "]";

        }

    }
}
