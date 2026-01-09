package pt.ipp.ed.collections.list;

import java.util.Iterator;
import pt.ipp.ed.collections.common.DoubleNode;
import pt.ipp.ed.collections.exceptions.NonComparableElementException;
import pt.ipp.ed.collections.interfaces.OrderedListADT;

/**
 * DoubleLinkedList represents a linked implementation of a ordered list.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class DoubleLinkedOrderedList<T> extends DoubleLinkedList<T> implements OrderedListADT<T> {

    /**
     * Creates an empty list using the default capacity.
     */
    public DoubleLinkedOrderedList() {
        super();
    }

    /**
     * Adds the specified Comparable element to this list, keeping the elements
     * in sorted order.
     *
     * @param element the element to be added to the list
     */
    @Override
    public void add(T element) {
        Comparable temp;
        if (element instanceof Comparable) {
            temp = (Comparable) element;
        } else {
            throw new NonComparableElementException("double ordered list");
        }

        DoubleNode<T> traverse = front;
        DoubleNode<T> newnode = new DoubleNode<T>(element);
        boolean found = false;

        if (isEmpty()) {
            front = newnode;
            rear = newnode;
        } else if (temp.compareTo(rear.getElement()) >= 0) {
            rear.setNext(newnode);
            newnode.setPrevious(rear);
            newnode.setNext(null);
            rear = newnode;
        } else if (temp.compareTo(front.getElement()) <= 0) {
            front.setPrevious(newnode);
            newnode.setNext(front);
            newnode.setPrevious(null);
            front = newnode;
        } else {
            while ((temp.compareTo(traverse.getElement()) > 0)) {
                traverse = traverse.getNext();
            }

            newnode.setNext(traverse);
            newnode.setPrevious(traverse.getPrevious());
            traverse.getPrevious().setNext(newnode);
            traverse.setPrevious(newnode);
        }
        count++;
        modCount++;

    }

    public T[] invert() {
        int i = 1;
        T vetor[] = (T[]) new Object[this.size()];
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            vetor[this.size() - i] = it.next();
            i++;
        }
        return vetor;
    }

}
