package pt.ipp.ed.collections.common;

/**
 * DoubleNode represents a node in a doubly linked list.
 *
 * @author ESTG
 * @version 1.0, 7/10/2023
 */
public class DoubleNode<E> {

    /**
     * reference to next node in list
     */
    private DoubleNode<E> next;

    /**
     * element stored at this node
     */
    private E element;

    /**
     * reference to previous node in list
     */
    private DoubleNode<E> previous;

    /**
     * Creates an empty node.
     */
    public DoubleNode() {
        next = null;
        element = null;
        previous = null;
    }

    /**
     * Creates a node storing the specified element.
     *
     * @param elem the element to be stored into the new node
     */
    public DoubleNode(E elem) {
        next = null;
        element = elem;
        previous = null;
    }

    /**
     * Returns the node that follows this one.
     *
     * @return the node that follows the current one
     */
    public DoubleNode<E> getNext() {

        return next;
    }

    /**
     * Sets the node that follows this one.
     *
     * @param dnode the node to be set as the one to follow the current one
     */
    public void setNext(DoubleNode<E> dnode) {
        this.next = dnode;
    }

    /**
     * Returns the node that precedes this one.
     *
     * @return the node that precedes the current one
     */
    public DoubleNode<E> getPrevious() {
        return previous;
    }

    /**
     * Sets the node that precedes this one.
     *
     * @param dnode the node to be set as the one to precede the current one
     */
    public void setPrevious(DoubleNode<E> dnode) {
        previous = dnode;
    }

    /**
     * Returns the element stored in this node.
     *
     * @return the element stored in this node
     */
    public E getElement() {
        return element;
    }

    /**
     * Sets the element stored in this node.
     *
     * @param elem the element to be stored in this node
     */
    public void setElement(E elem) {
        element = elem;
    }
}
