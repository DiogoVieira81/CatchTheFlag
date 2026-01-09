package pt.ipp.ed.collections.interfaces;

/**
 * OrderedListADT defines the interface to an ordered list collection. Only
 * Comparable elements are stored, kept in the order determined by
 * the inherent relationship among the elements.
 *
 * @author ESTG
 * @version 1.0, 07/11/2023
 */
public interface OrderedListADT<T> extends ListADT<T> {

    /**
     * Adds the specified element to this list at the proper location.
     *
     * @param element the element to be added to this list
     */
    public void add(T element);
}
