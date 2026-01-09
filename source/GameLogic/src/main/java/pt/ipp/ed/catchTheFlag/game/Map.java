package pt.ipp.ed.catchTheFlag.game;

import pt.ipp.ed.collections.exceptions.ElementNotFoundException;
import pt.ipp.ed.collections.graph.Network;
import pt.ipp.ed.collections.interfaces.StackADT;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.list.LinkedUnorderedList;
import pt.ipp.ed.collections.queue.PriorityQueue;
import pt.ipp.ed.collections.stack.LinkedStack;

public class Map extends Network<Location> {
    private String name;

    /**
     * the map's constructor
     */
    public Map(String name) {
        this.name = name.replaceAll(" ", "-");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addLocation(Location location) {
        this.addVertex(location);
    }

    public void addStreet(Location source, Location destination, double distance) {
        this.addEdge(source, destination, distance);
    }

    /**
     * Add street between two locations by name.
     * <p>
     * This method will be helpful when connecting locations when we don't have a reference for the location.
     *
     * @param source
     * @param destination
     * @param distance
     */
    public void addStreet(String source, String destination, double distance) {
        this.addEdge(getLocationByName(source), getLocationByName(destination), distance);
    }

    public Location[] getLocations() {
        Location[] locations = new Location[this.size()];
        System.arraycopy(this.vertices, 0, locations, 0, this.size());

        return locations;
    }

    public Location[] getNeighbors(Location location) {
        int index = getIndexForVertex(location);
        UnorderedListADT<Location> result = new LinkedUnorderedList<Location>();
        Location[] locations = this.getLocations();

        for (int i = 0; i < size(); i++) {
            if (edges[index][i] > 0) {
                result.addToRear(locations[i]);
            }
        }

        // convert list into an array. this is helpful to have direct access to elements.
        Location[] locationsArrays =  new Location[result.size()];
        for (int i = 0; i < locationsArrays.length; i++) {
            locationsArrays[i] = result.removeFirst();
        }

        return locationsArrays;
    }

    public Location getLocationByName(String name) {
        for (Location location : getLocations()) {
            if (location.getName().equals(name)) {
                return location;
            }
        }

        throw new ElementNotFoundException("location does not exist");
    }

    public UnorderedListADT<Location> shortestPath(Location source, Location target) {
        int sourceIndex = getIndexForVertex(source);
        int targetIndex = getIndexForVertex(target);

        boolean[] visited = new boolean[edges.length];
        int[] previous = new int[edges.length];
        int[] distances = new int[edges.length];

        for (int index = 0; index < edges.length; index++) {
            distances[index] = Integer.MAX_VALUE;
            visited[index] = false;
        }
        distances[sourceIndex] = 0;
        previous[sourceIndex] = -1;
        visited[sourceIndex] = true;

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int index = 0; index < edges.length; index++) {
            previous[index] = sourceIndex;
            priorityQueue.addElement(index, distances[index]);
        }

        while (!priorityQueue.isEmpty()) {
            int currentLocation = priorityQueue.removeMin().getElement();

            for (int possibleNeighbor = 0; possibleNeighbor < edges.length; possibleNeighbor++) {
                // when the is no connection between the locations skip for the next iteration
                if (edges[currentLocation][possibleNeighbor] == 0) {
                    continue;
                }

                if (visited[possibleNeighbor]) {
                    continue;
                }

                if (distances[currentLocation] + edges[currentLocation][possibleNeighbor] < distances[possibleNeighbor]) {
                    distances[possibleNeighbor] = distances[currentLocation] + edges[currentLocation][possibleNeighbor];
                    previous[possibleNeighbor] = currentLocation;
                    visited[possibleNeighbor] = true;

                    // rebuild the priority queue
                    priorityQueue.addElement(possibleNeighbor, distances[possibleNeighbor]);
//                    priorityQueue = new PriorityQueue<>();
//                    for (int index = 0; index < edges.length; index++) {
//                        priorityQueue.addElement(index, distances[index]);
//                    }
                }
            }
        }

        // walk the path backwards
        UnorderedListADT<Location> path = new LinkedUnorderedList<>();
        int currentIndex = targetIndex;
        path.addToFront(getVertexByIndex(targetIndex));
        while (currentIndex != sourceIndex) {
            currentIndex = previous[currentIndex];
            path.addToFront(getVertexByIndex(currentIndex));
        }

        return path;
    }

    @Override
    public String toString() {
        return "Map{" +
                "name=" + name +
                '}';
    }
}

