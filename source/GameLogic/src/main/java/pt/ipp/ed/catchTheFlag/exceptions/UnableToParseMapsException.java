package pt.ipp.ed.catchTheFlag.exceptions;

/**
 * This exception happens when isn't possible to parse the maps.
 */
public class UnableToParseMapsException extends Exception {
    public UnableToParseMapsException(String message) {
        super(message);
    }
}
