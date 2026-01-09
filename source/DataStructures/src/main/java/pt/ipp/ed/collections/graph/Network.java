/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pt.ipp.ed.collections.graph;

import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.exceptions.UnknownPathException;
import pt.ipp.ed.collections.interfaces.NetworkADT;
import pt.ipp.ed.collections.interfaces.QueueADT;
import pt.ipp.ed.collections.queue.LinkedQueue;

import java.util.Arrays;

/**
 *
 * @author xavie
 * @param <T>
 */
public class Network<T> extends MatrixGraph<T> implements NetworkADT<T> {

    @Override
    public void addEdge(T vertex1, T vertex2, double weight) throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("The graph is empty");
        }

        int index1 = getIndexForVertex(vertex1);
        int index2 = getIndexForVertex(vertex2);
        if (index1 == -1 || index2 == -1) {
            throw new IllegalArgumentException("One or more of the vertices does not exist in the graph");
        }

        edges[index1][index2] = (int) weight;
    }

    /**
     * getter for the edge weight
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     * @return the weight of the edge
     * @throws EmptyCollectionException
     */
    public double getEdgeWeight(T vertex1, T vertex2) throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("The graph is empty");
        }

        int index1 = getIndexForVertex(vertex1);
        int index2 = getIndexForVertex(vertex2);
        if (index1 == -1 || index2 == -1) {
            throw new IllegalArgumentException("One or more of the vertices does not exist in the graph");
        }

        return edges[index1][index2];
    }

    @Override
    public double shortestPathWeight(T vertex1, T vertex2) throws EmptyCollectionException, UnknownPathException {
        if (isEmpty()) {
            throw new EmptyCollectionException("The graph is empty");
        }

        int index1 = getIndexForVertex(vertex1);
        int index2 = getIndexForVertex(vertex2);
        if (index1 == -1 || index2 == -1) {
            throw new IllegalArgumentException("One or more of the vertices does not exist in the graph");
        }

//        int[] predecessor = new int[numVertices];
        double[] pathWeight = new double[numVertices];
        QueueADT<Integer> traversalOrder = new LinkedQueue<>();

        boolean[] visited = new boolean[numVertices];
        visited[index1] = true;
        pathWeight[index1] = 0;
        traversalOrder.enqueue(index1);

        while (!traversalOrder.isEmpty()) {
            int currentIndex = traversalOrder.dequeue();
            if (currentIndex == index2) {
                break;
            }

            for (int i = 0; i < numVertices; i++) {
                if (edges[currentIndex][i] != 0 && !visited[i]) {
                    pathWeight[i] = pathWeight[currentIndex] + edges[currentIndex][i];
//                    predecessor[i] = currentIndex;
                    visited[i] = true;
                    traversalOrder.enqueue(i);
                }
            }
        }

        if (!visited[index2]) {
            throw new UnknownPathException("There is no path from " + vertex1 + " to " + vertex2);
        }

//        UnorderedListADT<T> path = new ArrayUnorderedList<>();
//        int current = index2;
//        while (current != index1) {
//            path.addToFront(vertices[current]);  // Add to the front to maintain the correct order
//            current = predecessor[current];
//        }
//        path.addToFront(vertices[index1]);  // Add the starting vertex

        double resultWeight = 0;
        for (double weight: pathWeight) {
            resultWeight += weight;
        }

        return resultWeight;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Vertices: ").append(Arrays.toString(vertices)).append("\n");
        sb.append("Edges:\n");

        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                sb.append(edges[i][j]).append("\t");
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
