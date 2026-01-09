package pt.ipp.ed.collections.list;

import pt.ipp.ed.collections.common.LinearNode;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;

/**
 * LinkedUnorderedList represents a linked implementation of a UnorderedList list.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class LinkedUnorderedList<T> extends LinkedList<T> implements UnorderedListADT<T> {

    @Override
    public void addToFront(T newValue) {
        LinearNode<T> refNewNode = new LinearNode<>(newValue);
        if (isEmpty()) {
            this.tail = refNewNode;
        } else {
            //o novo nó vai ter um proximo que é o endereço do head
            refNewNode.setNext(this.head);
        }
        this.head = refNewNode;
        this.count++;
        this.modCount++;
    }

    @Override
    public void addToRear(T newValue) {
        LinearNode<T> refNewNode = new LinearNode<>(newValue);
        if (isEmpty()) {
            this.head = refNewNode;
        } else {
            //o ultimo vai ter um proximo que é o novoElemento ou seja a referencia do novo nó
            this.tail.setNext(refNewNode);
        }
        this.tail = refNewNode;
        this.count++;
        this.modCount++;
    }

    @Override
    public void addAfter(T element, T target) {
        throw new UnsupportedOperationException("Not supported yet.");
    }


    
    
}
