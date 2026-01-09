package pt.ipp.ed.collections.exceptions;

/**
 * EmptyCollectionException represents the situation in which a collection is empty.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 17/10/2023
 */
public class EmptyCollectionException extends RuntimeException {

    /**
     * Sets up this exception with an appropriate message.
     *
     * @param collection String representing the name of the collection
     */
    public EmptyCollectionException(String collection) {
        super("The " + collection + " is empty.");
    }
}
