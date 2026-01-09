package pt.ipp.ed.collections.list;

import pt.ipp.ed.collections.exceptions.NonComparableElementException;
import pt.ipp.ed.collections.interfaces.OrderedListADT;

/**
 * ArrayOrderedList represents an array implementation of a Ordered list.
 * Adds the specified Comparable element to this list, keeping
 * the elements in sorted order.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class ArrayOrderedList<T> extends ArrayList<T> implements OrderedListADT<T> {

    /**
     * Creates an empty list using the default capacity.
     */
    public ArrayOrderedList() {
        super();
    }

    /**
     * Creates an empty list using the specified capacity.
     *
     * @param initialCapacity
     */
    public ArrayOrderedList(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * Adds the specified Comparable element to the list, keeping the elements
     * in sorted order.
     */
    @Override
    public void add(T element) {
        // se o elemento a adicionar nao implementa Comparable, ignoramos.
        if (!(element instanceof Comparable)) {
            throw new NonComparableElementException("OrderedList");
        }

        // Creates a temporary compator
        Comparable<T> temp = (Comparable<T>) element;

        // Checks if the size is sufficient, if not, the array expands
        if (this.size() == list.length) {
            expandCapacity();
        }

        // Find the insertion
        int scan = 0;
        while (scan < this.rear && temp.compareTo(this.list[scan]) > 0) {
            scan++;
        }

        // Drag all elements above the position of the new element to the side (+1)
        for (int index = this.rear; index > scan; index--) {
            this.list[index] = this.list[index - 1];
        }

        // Adds the element
        this.list[scan] = element;

        this.rear++;
        modCount++;
    }

}
