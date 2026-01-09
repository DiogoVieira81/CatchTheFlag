package pt.ipp.ed.collections.list;

import pt.ipp.ed.collections.exceptions.ElementNotFoundException;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;

/**
 * ArrayUnorderedList represents an array implementation of a Unordered list.
 * The elements are stored in any order the user desires.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class ArrayUnorderedList<T> extends ArrayList<T> implements UnorderedListADT<T> {

    /**
     * Creates an empty list using the default capacity.
     */
    public ArrayUnorderedList() {
        super();
    }

    /**
     * Creates an empty list using the specified capacity.
     * @param initialCapacity
     */
    public ArrayUnorderedList(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * Adds the specified element to the front of this list.
     *
     * @param element the element to be added to the front of this list
     */
    @Override
    public void addToFront(T element) {
        // Checks if the size is sufficient, if not, the array expands
        if (this.size() == list.length) {
            expandCapacity();
        }
        // shift elements to make room
        int index = rear;
        while (index >= 0 && rear > 0 && index >= 1) {
            list[index] = list[index - 1];
            index--;
        }
        list[0] = element;
        this.rear++;

    }

    /**
     * Adds the specified element to the rear of this list.
     *
     * @param element the element to be added to the rear of this list
     */
    @Override
    public void addToRear(T element) {
        // Checks if the size is sufficient, if not, the array expands
        if (this.size() == list.length) {
            expandCapacity();
        }
        this.list[rear] = element;
        this.rear++;

    }

    /**
     * Adds the specified element after the specified target.
     *
     * @param element the element to be added after the target
     * @param target the target is the item that the element will be added after
     */
    @Override
    public void addAfter(T element, T target) {
        if (size() == list.length) {
            expandCapacity();
        }

        int i = 0;
        while (i < rear && !target.equals(list[i])) {
            i++;
        }

        if (i == rear) {
            throw new ElementNotFoundException("list");
        }

        i++;
        for (int j = rear; j > i; j--) {
            list[j] = list[j - 1];
        }

        list[i] = element;
        rear++;
    }

}
