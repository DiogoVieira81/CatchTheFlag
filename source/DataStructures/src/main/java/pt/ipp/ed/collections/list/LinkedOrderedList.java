package pt.ipp.ed.collections.list;

import pt.ipp.ed.collections.common.LinearNode;
import pt.ipp.ed.collections.exceptions.NonComparableElementException;
import pt.ipp.ed.collections.interfaces.OrderedListADT;

/**
 * LinkedOrderedList represents a linked implementation of a OrderedList list.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class LinkedOrderedList<T> extends LinkedList<T> implements OrderedListADT<T> {

    //Optei por adicionar no inicio para evitar o comparable embora estaraa incorreto
    @Override
    public void add(T element) {
        if (!(element instanceof Comparable)) {
            throw new NonComparableElementException("LinkedOrderedList");
        }

        Comparable<T> comparableElement = (Comparable<T>) element;

        LinearNode<T> current = head;
        LinearNode<T> previous = null;
        LinearNode<T> newNode = new LinearNode<T>(element);
        boolean found = false;

        if (isEmpty()) // list is empty
        {
            head = newNode;
            tail = newNode;
        } else if (comparableElement.compareTo(head.getElement()) <= 0) // element goes in front
        {
            newNode.setNext(head);
            head = newNode;
        } else if (comparableElement.compareTo(tail.getElement()) >= 0) // element goes at tail
        {
            tail.setNext(newNode);
            tail = newNode;
        } else // element goes in the middle
        {
            while ((comparableElement.compareTo(current.getElement()) > 0)) {
                previous = current;
                current = current.getNext();
            }

            newNode.setNext(current);
            previous.setNext(newNode);
        }

        count++;
        modCount++;
    }
}
