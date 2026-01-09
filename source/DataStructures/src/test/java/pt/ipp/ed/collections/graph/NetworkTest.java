package pt.ipp.ed.collections.graph;

import org.junit.jupiter.api.Test;
import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.exceptions.UnknownPathException;


import static org.junit.jupiter.api.Assertions.*;

class NetworkTest {

    @Test
    void addEdge_shouldAddEdgeBetweenVertices() throws EmptyCollectionException, UnknownPathException {
        Network<String> network = new Network<>();
        network.addVertex("A");
        network.addVertex("B");
        network.addEdge("A", "B", 5.0);

        // Verify that the edge is added
        assertEquals(5.0, network.getEdgeWeight("A", "B"));
    }

    @Test
    void addEdge_emptyGraph_shouldThrowEmptyCollectionException() {
        Network<String> network = new Network<>();

        // Verify that adding an edge to an empty graph throws EmptyCollectionException
        assertThrows(EmptyCollectionException.class, () -> network.addEdge("A", "B", 5.0));
    }

    @Test
    void shortestPathWeight_shouldReturnShortestPath() throws EmptyCollectionException, UnknownPathException {
        Network<String> network = new Network<>();
        network.addVertex("A");
        network.addVertex("B");
        network.addVertex("C");
        network.addEdge("A", "B", 2.0);
        network.addEdge("B", "C", 3.0);

        System.out.println(network.toString());
        // Verify that the shortest path is returned
        double shortestPathWeight = network.shortestPathWeight("A", "C");

        assertEquals(5.0, shortestPathWeight);
    }

    @Test
    void shortestPathWeight_noPath_shouldThrowUnknownPathException() throws EmptyCollectionException {
        Network<String> network = new Network<>();
        network.addVertex("A");
        network.addVertex("B");

        // Verify that attempting to find a path between disconnected vertices throws UnknownPathException
        assertThrows(UnknownPathException.class, () -> network.shortestPathWeight("A", "B"));
    }

    @Test
    void shortestPathWeight_invalidVertex_shouldThrowEmptyCollectionException() throws EmptyCollectionException {
        Network<String> network = new Network<>();

        // Verify that attempting to find a path with an invalid vertex throws EmptyCollectionException
        assertThrows(EmptyCollectionException.class, () -> network.shortestPathWeight("A", "B"));
    }

}
