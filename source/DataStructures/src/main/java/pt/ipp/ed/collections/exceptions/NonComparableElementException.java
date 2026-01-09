package pt.ipp.ed.collections.exceptions;

/**
 * NonComparableElementException Represents the situation in which an attempt
 * is made to add an element that is not comparable to an ordered collection.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 7/11/2023
 */
public class NonComparableElementException extends RuntimeException {

    /**
     * Sets up this exception with an appropriate message.
     *
     * @param collection String representing the name of the collection
     */
    public NonComparableElementException(String collection) {
        super("The " + collection + " requires comparable elements.");
    }
}
