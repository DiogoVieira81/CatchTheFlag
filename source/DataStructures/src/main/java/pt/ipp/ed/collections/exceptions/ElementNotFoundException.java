package pt.ipp.ed.collections.exceptions;

/**
 * ElementNotFoundException represents the situation in which a target element
 * is not present in a collection.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class ElementNotFoundException extends RuntimeException {

    /**
     * Sets up this exception with an appropriate message.
     * 
     * @param collection String representing the name of the collection
     */
    public ElementNotFoundException(String collection) {
        super("The target element is not in this " + collection);
    }
}
