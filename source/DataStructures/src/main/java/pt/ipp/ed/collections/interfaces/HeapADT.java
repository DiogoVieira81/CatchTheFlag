package pt.ipp.ed.collections.interfaces;

import pt.ipp.ed.collections.exceptions.EmptyCollectionException;

/**
 * HeapADT defines the interface to a heap.
 *
 * @author ESTG
 * @version 1.0, 19/12/2023
 */
public interface HeapADT<T> extends BinaryTreeADT<T> {

    /**
     * Adds the specified object to this heap.
     *
     * @param obj the element to added to this head
     */
    public void addElement(T obj);

    /**
     * Removes element with the lowest value from this heap.
     *
     * @return the element with the lowest value from this heap
     */
    public T removeMin() throws EmptyCollectionException;

    /**
     * Returns a reference to the element with the lowest value in this heap.
     *
     * @return a reference to the element with the lowest value in this heap
     */
    public T findMin() throws EmptyCollectionException;

}
