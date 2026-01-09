package pt.ipp.ed.collections.list;

import pt.ipp.ed.collections.common.DoubleNode;
import pt.ipp.ed.collections.exceptions.ElementNotFoundException;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;

/**
 * DoubleLinkedList represents a linked implementation of a unordered list.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class DoubleLinkedUnorderedList<T> extends DoubleLinkedList<T> implements UnorderedListADT<T> {

    /**
     * Adds a new element at the beginning of the list.
     *
     * @param element The element to be added to this list
     */
    @Override
    public void addToFront(T element) {
        DoubleNode<T> refNewNode = new DoubleNode<>(element);
        if (isEmpty()) {
            this.rear = refNewNode;
        } else {
            //o novo nó vai ter um proximo que é o novoElemento
            refNewNode.setNext(this.front);
            this.front.setPrevious(refNewNode);
        }
        this.front = refNewNode;
        this.count++;
        this.modCount++;
    }

    /**
     * Adds a new element at the end of the list.
     *
     * @param element The element to be added to this list
     */
    @Override
    public void addToRear(T element) {
        DoubleNode<T> refNewNode = new DoubleNode<>(element);
        if (isEmpty()) {
            this.front = refNewNode;
        } else {
            //o ultimo vai ter um proximo que é a referencia do novo elemento
            this.rear.setNext(refNewNode);
            refNewNode.setPrevious(this.rear);
        }
        this.rear = refNewNode;
        this.count++;
        this.modCount++;
    }

    /**
     * Adds a new element after another already inserted in the list.
     *
     * @param element The element to be added to this list
     * @param target Target element
     */
    @Override
    public void addAfter(T element, T target) throws ElementNotFoundException {
        DoubleNode<T> newNode = new DoubleNode<T>(element);
        DoubleNode<T> cur = this.front.getNext();

        // Creates a temporary compator
        Comparable<T> comp = (Comparable<T>) target;

        // Search for target
        while (cur.getNext() != null && !comp.equals(cur.getElement())) {
            cur = cur.getNext();
        }

        // If the target is not found
        if (!cur.getElement().equals(target)) {
            throw new ElementNotFoundException("Not found");
        }

        // Adds the new Node
        newNode.setNext(cur.getNext());
        newNode.setPrevious(cur);
        cur.getNext().setPrevious(newNode);
        cur.setNext(newNode);

        // Increments the count
        this.count++;
        this.modCount++;
    }

    public DoubleNode<T> getFront() {
        return front;
    }
    
    
}
