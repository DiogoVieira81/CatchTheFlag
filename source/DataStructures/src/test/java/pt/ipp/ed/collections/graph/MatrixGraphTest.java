package pt.ipp.ed.collections.graph;

import org.junit.jupiter.api.Test;
import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.list.DoubleLinkedUnorderedList;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;


class MatrixGraphTest {

    @Test
    void addVertexAndRemoveVertex() throws EmptyCollectionException {
        MatrixGraph<String> graph = new MatrixGraph<>();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");

        graph.addEdge("A", "B"); // Connect A and B
        graph.addEdge("B", "C"); // Connect B and C

        assertTrue(graph.size() == 3);
        assertTrue(graph.isConnected());

        graph.removeVertex("B");

        assertTrue(graph.size() == 2);
        assertFalse(graph.isConnected());
    }

    @Test
    void addEdgeAndRemoveEdge() throws EmptyCollectionException {
        MatrixGraph<String> graph = new MatrixGraph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");

        graph.addEdge("A", "B");
        graph.addEdge("B", "C");

        assertTrue(graph.size() == 3);
        assertTrue(graph.isConnected());

        graph.removeEdge("A", "B");

        assertTrue(graph.size() == 3);
        assertFalse(graph.isConnected());
    }

    @Test
    void iteratorBFS() throws EmptyCollectionException {
        MatrixGraph<String> graph = new MatrixGraph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");

        DoubleLinkedUnorderedList<String> expectedList = new DoubleLinkedUnorderedList<>();
        expectedList.addToRear("A");
        expectedList.addToRear("B");
        expectedList.addToRear("C");
        expectedList.addToRear("D");

        DoubleLinkedUnorderedList<String> actualList = toDoubleLinkedList(graph.iteratorBFS("A"));

        assertEquals(expectedList.toString(), actualList.toString());
    }

    // Helper method to convert an iterator to a DoubleLinkedUnorderedList
    private <T> DoubleLinkedUnorderedList<T> toDoubleLinkedList(Iterator<T> iterator) {
        DoubleLinkedUnorderedList<T> list = new DoubleLinkedUnorderedList<>();
        iterator.forEachRemaining(list::addToRear);
        return list;
    }

    @Test
    void iteratorDFS() {
        MatrixGraph<String> graph = new MatrixGraph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");

        DoubleLinkedUnorderedList<String> expectedList = new DoubleLinkedUnorderedList<>();
        expectedList.addToRear("A");
        expectedList.addToRear("B");
        expectedList.addToRear("C");
        expectedList.addToRear("D");

        DoubleLinkedUnorderedList<String> actualList = toDoubleLinkedList(graph.iteratorDFS("A"));

        assertEquals(expectedList.toString(), actualList.toString());
    }

    @Test
    void iteratorShortestPath() throws EmptyCollectionException {
        MatrixGraph<String> graph = new MatrixGraph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");

        DoubleLinkedUnorderedList<String> expectedList = new DoubleLinkedUnorderedList<>();
        expectedList.addToRear("A");
        expectedList.addToRear("B");
        expectedList.addToRear("C");
        expectedList.addToRear("D");

        DoubleLinkedUnorderedList<String> actualList = toDoubleLinkedList(graph.iteratorShortestPath("A", "D"));

        assertEquals(expectedList.toString(), actualList.toString());
    }

    @Test
    void isEmpty() {
        MatrixGraph<String> graph = new MatrixGraph<>();
        assertTrue(graph.isEmpty());

        graph.addVertex("A");
        assertFalse(graph.isEmpty());

        graph.removeVertex("A");
        assertTrue(graph.isEmpty());
    }

    @Test
    void size() {
        MatrixGraph<String> graph = new MatrixGraph<>();
        assertTrue(graph.size() == 0);

        graph.addVertex("A");
        graph.addVertex("B");
        assertTrue(graph.size() == 2);

        graph.removeVertex("A");
        assertTrue(graph.size() == 1);
    }
}
