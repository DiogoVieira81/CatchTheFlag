package pt.ipp.ed.collections.interfaces;

import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.exceptions.UnknownPathException;

/**
 * NetworkADT defines the interface to a network.
 *
 * @author ESTG
 * @version 1.0, 02/01/2024
 */
public interface NetworkADT<T> extends GraphADT<T> {

    /**
     * Inserts an edge between two vertices of this graph.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     * @param weight  the weight
     * @throws pt.ipp.ed.collections.exceptions.EmptyCollectionException
     */
    public void addEdge(T vertex1, T vertex2, double weight) throws EmptyCollectionException;

    /**
     * Returns the weight of the shortest path in this network.
     *
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     * @return the weight of the shortest path in this network
     */
    public double shortestPathWeight(T vertex1, T vertex2) throws EmptyCollectionException, UnknownPathException;
}
