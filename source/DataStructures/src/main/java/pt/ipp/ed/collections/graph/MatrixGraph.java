package pt.ipp.ed.collections.graph;

import pt.ipp.ed.collections.exceptions.EmptyCollectionException;
import pt.ipp.ed.collections.interfaces.GraphADT;
import pt.ipp.ed.collections.interfaces.QueueADT;
import pt.ipp.ed.collections.interfaces.StackADT;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.list.ArrayUnorderedList;
import pt.ipp.ed.collections.queue.LinkedQueue;
import pt.ipp.ed.collections.stack.LinkedStack;
import java.util.Arrays;
import java.util.Iterator;


public class MatrixGraph<T> implements GraphADT<T> {

    protected final int DEFAULT_CAPACITY = 5;
    protected int numVertices;
    protected int maxVertices;
    protected T[] vertices;
    protected int[][] edges;
    protected boolean[] marks;  // marks[i] is mark for vertices[i]

    public MatrixGraph() {
        numVertices = 0;
        maxVertices = DEFAULT_CAPACITY;
        vertices = (T[]) new Object[DEFAULT_CAPACITY];
        marks = new boolean[DEFAULT_CAPACITY];
        edges = new int[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
    }

    public MatrixGraph(int maxV) {
        numVertices = 0;
        maxVertices = maxV;
        vertices = (T[]) new Object[maxV];
        marks = new boolean[maxV];
        edges = new int[maxV][maxV];
    }

    public int getIndexForVertex(T vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("null vertex");
        }

        for (int index = 0; index < size(); index++) {
            if (vertices[index].equals(vertex)) {
                return index;
            }
        }

        return -1;
    }

    private void expandCapacity() {
        int newCapacity = vertices.length * 2;

        // Copy existing vertices to the new array
        T[] newVertices = Arrays.copyOf(vertices, newCapacity);

        // Copy existing edges to the new 2D array
        int[][] newEdges = new int[newCapacity][newCapacity];
        for (int i = 0; i < numVertices; i++) {
            System.arraycopy(edges[i], 0, newEdges[i], 0, numVertices);
        }

        // Update references to the new arrays
        vertices = newVertices;
        edges = newEdges;
    }

    @Override
    public void addVertex(T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }

        vertices[numVertices] = vertex;
        for (int i = 0; i <= numVertices; i++) {
            edges[numVertices][i] = 0;
            edges[i][numVertices] = 0;
        }
        numVertices++;
    }

    public T getVertexByIndex(int index) {
        return this.vertices[index];
    }

    @Override
    public void removeVertex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertex.equals(vertices[i])) {
                removeVertex(i);
                return;
            }
        }
    }

    public void removeVertex(int index) {
        if (indexIsValid(index)) {
            numVertices--;

            for (int i = index; i < numVertices; i++) {
                vertices[i] = vertices[i + 1];
            }

            for (int i = index; i < numVertices; i++) {
                System.arraycopy(edges[i + 1], 0, edges[i], 0, numVertices);
            }

            for (int i = 0; i < numVertices; i++) {
                System.arraycopy(edges[i], index + 1, edges[i], index, numVertices - index);
            }

            // Clear edges related to the removed vertex
            for (int i = 0; i < numVertices; i++) {
                edges[numVertices][i] = 0;
                edges[i][numVertices] = 0;
            }
        }
    }
    // Assuming you have a method like this to check if the index is valid
    private boolean indexIsValid(int index) {
        return index >= 0 && index < numVertices;
    }

    @Override
    public void addEdge(T vertex1, T vertex2) {
        int index1 = getIndexForVertex(vertex1);
        int index2 = getIndexForVertex(vertex2);
        if (index1 == -1 || index2 == -1) {
            throw new IllegalArgumentException("One or more of the vertices does not exist in the graph");
        }
        edges[index1][index2] = 1;
    }

    /**
     * removes an edge from the graph
     * @param vertex1 the first vertex
     * @param vertex2 the second vertex
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        removeEdge(getIndexForVertex(vertex1), getIndexForVertex(vertex2));
    }

    /**
     * removes an edge from the graph
     * @param index1 the index of the first vertex
     * @param index2 the index of the second vertex
     */
    private void removeEdge(int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2)) {
            edges[index1][index2] = 0;
            edges[index2][index1] = 0;
        }
    }

    /**
     * Get the total degree of the graph.
     *
     * @return
     */
    public int totalDegree() {
        int count = 0;
        for (int x = 0; x < numVertices; x++) {
            for (int y = 0; y < numVertices; y++) {
                if (edges[x][y] > 0) {
                    count++;
                }
            }
        }

        return count;
    }

    @Override
    public Iterator<T> iteratorBFS(T startVertex) throws EmptyCollectionException {
        QueueADT<T> traversalOrder = new LinkedQueue<>();
        UnorderedListADT<T> visitedVertices = new ArrayUnorderedList<>();

        int startIndex = getIndexForVertex(startVertex);
        if (startIndex == -1) {
            throw new IllegalArgumentException("The start vertex does not exist in the graph");
        }

        boolean[] visited = new boolean[numVertices];
        visited[startIndex] = true;
        traversalOrder.enqueue(startVertex);
        visitedVertices.addToRear(startVertex);

        while (!traversalOrder.isEmpty()) {
            T currentVertex = traversalOrder.dequeue();
            int currentIndex = getIndexForVertex(currentVertex);

            for (int i = 0; i < numVertices; i++) {
                if (edges[currentIndex][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    traversalOrder.enqueue(vertices[i]);
                    visitedVertices.addToRear(vertices[i]);
                }
            }
        }

        return visitedVertices.iterator();
    }

    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        StackADT<T> traversalOrder = new LinkedStack<>();
        ArrayUnorderedList<T> visitedVertices = new ArrayUnorderedList<>();

        int startIndex = getIndexForVertex(startVertex);
        if (startIndex == -1) {
            throw new IllegalArgumentException("The start vertex does not exist in the graph");
        }

        boolean[] visited = new boolean[numVertices];
        visited[startIndex] = true;
        traversalOrder.push(startVertex);
        visitedVertices.addToRear(startVertex);

        while (!traversalOrder.isEmpty()) {
            T currentVertex = traversalOrder.pop();
            int currentIndex = getIndexForVertex(currentVertex);

            for (int i = 0; i < numVertices; i++) {
                if (edges[currentIndex][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    traversalOrder.push(vertices[i]);
                    visitedVertices.addToRear(vertices[i]);
                }
            }
        }

        return visitedVertices.iterator();
    }

    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) throws EmptyCollectionException {
        ArrayUnorderedList<T> path = new ArrayUnorderedList<>();

        int startIndex = getIndexForVertex(startVertex);
        int targetIndex = getIndexForVertex(targetVertex);
        if (startIndex == -1 || targetIndex == -1) {
            throw new IllegalArgumentException("One or more of the vertices does not exist in the graph");
        }

        int[] predecessor = new int[numVertices];
        LinkedQueue<Integer> traversalOrder = new LinkedQueue<>();

        boolean[] visited = new boolean[numVertices];
        visited[startIndex] = true;
        traversalOrder.enqueue(startIndex);

        while (!traversalOrder.isEmpty()) {
            int currentIndex = traversalOrder.dequeue();
            if (currentIndex == targetIndex) {
                break;
            }

            for (int i = 0; i < numVertices; i++) {
                if (edges[currentIndex][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    predecessor[i] = currentIndex;
                    traversalOrder.enqueue(i);
                }
            }
        }

        // If the target vertex was not visited, there is no path to it
        if (!visited[targetIndex]) {
            return path.iterator();
        }

        // Trace the path from the target vertex to the start vertex
        LinkedStack<T> reversePath = new LinkedStack<>();
        int index = targetIndex;
        while (index != startIndex) {
            reversePath.push(vertices[index]);
            index = predecessor[index];
        }
        reversePath.push(vertices[startIndex]);

        // Reverse the path to get the correct order
        while (!reversePath.isEmpty()) {
            path.addToRear(reversePath.pop());
        }

        return path.iterator();
    }

    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

    @Override
    public boolean isConnected() throws EmptyCollectionException {
        Iterator<T> it = iteratorBFS(vertices[0]);
        int count = 0;
        while (it.hasNext()) {
            it.next();
            count++;
        }
        return count == numVertices;
    }

    @Override
    public int size() {
        return numVertices;
    }

}
