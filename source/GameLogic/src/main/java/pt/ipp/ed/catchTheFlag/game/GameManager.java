package pt.ipp.ed.catchTheFlag.game;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import pt.ipp.ed.catchTheFlag.exceptions.ElementNotFoundException;
import pt.ipp.ed.catchTheFlag.exceptions.InvalidStateException;
import pt.ipp.ed.catchTheFlag.exceptions.UnableToParseMapsException;
import pt.ipp.ed.catchTheFlag.game.bots.Bot;
import pt.ipp.ed.catchTheFlag.game.bots.BotDijkstra;
import pt.ipp.ed.catchTheFlag.interfaces.MapManager;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.list.ArrayUnorderedList;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

/**
 * @author xavie
 */
public class GameManager implements MapManager {
    /**
     * Name for the file where the maps will be saved to.
     */
    private final static String MAPS_FILENAME = "maps.json";

    /**
     * Current game state.
     */
    GameState gameState;

    /**
     * list that stores the game's maps
     */
    @JsonProperty("maps")
    private final UnorderedListADT<Map> maps;

    /**
     * list that stores the game's bots
     */
    @JsonProperty("bots")
    private final ArrayUnorderedList<BotDijkstra> bots;

    public GameManager() {
        this.maps = new ArrayUnorderedList<>();
        this.bots = new ArrayUnorderedList<>();
    }

    /**
     * helper method to find the bot
     *
     * @param botName the bot's name
     * @return the bot if found, null otherwise
     */
    private Bot findBot(String botName) {
        for (Bot bot : bots) {
            if (bot.getName().equals(botName)) {
                return bot;
            }
        }
        throw new ElementNotFoundException("Bot does not exist");
    }

    @Override
    public boolean addMap(Map map) {
        if (map != null) {
            maps.addToRear(map);
            return true;
        }
        return false;
    }

    @Override
    public void removeMap(String name) {
        this.maps.remove(this.findMapByName(name));
    }

    /**
     * helper method to find a map
     *
     * @param name Map's name
     * @return the map if found, null otherwise
     */
    public Map findMapByName(String name) {
        for (Map map : maps) {
            if (map.getName().equals(name)) {
                return map;
            }
        }

        throw new ElementNotFoundException("Map does not exist");
    }

    @Override
    public UnorderedListADT<Map> getMaps() {
        return maps;
    }

    @Override
    public void importMaps() throws FileNotFoundException, UnableToParseMapsException {
        ObjectMapper mapper = new ObjectMapper();

        File jsonFile = new File(MAPS_FILENAME);
        Scanner reader = new Scanner(jsonFile);
        StringBuilder jsonContent = new StringBuilder();

        while (reader.hasNextLine()) {
            jsonContent.append(reader.nextLine().trim());
        }

        ArrayNode mapsList;
        try {
            mapsList = (ArrayNode) mapper.readTree(jsonContent.toString());
        } catch (JsonProcessingException e) {
            throw new UnableToParseMapsException("it was impossible to parse the maps file");
        }
        for (JsonNode mapNode : mapsList) {
            ObjectNode mapObj = (ObjectNode) mapNode;

            Map map = new Map(mapObj.get("name").asText());

            // import locations
            ArrayNode locationsList = (ArrayNode) mapObj.get("locations");
            for (JsonNode nameNode : locationsList) {
                map.addLocation(new Location(nameNode.asText()));
            }

            // import streets
            ArrayNode streetsList = (ArrayNode) mapObj.get("streets");
            for (JsonNode streetNode : streetsList) {
                ArrayNode connection = (ArrayNode) streetNode;
                map.addStreet(connection.get(0).asText(), connection.get(1).asText(), connection.get(2).asDouble());
            }

            this.addMap(map);
        }
    }

    @Override
    public void exportMaps() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        // iterate all the maps and create the JSON representation of it
        ArrayNode listOfMaps = mapper.createArrayNode();
        for (Map map : this.getMaps()) {
            ObjectNode mapObj = mapper.createObjectNode();
            mapObj.put("name", map.getName());

            ArrayNode locationsList = mapper.createArrayNode();
            ArrayNode streetsList = mapper.createArrayNode();
            for (Location location : map.getLocations()) {
                locationsList.add(location.getName());

                // get streets for the location and add them to the array list of streets
                for (Location destination : map.getNeighbors(location)) {
                    ArrayNode connection = mapper.createArrayNode();
                    connection.add(location.getName());
                    connection.add(destination.getName());
                    connection.add(map.getEdgeWeight(location, destination));
                    streetsList.add(connection);
                }
            }
            mapObj.put("locations", locationsList);
            mapObj.put("streets", streetsList);

            listOfMaps.add(mapObj);
        }

        // writes the data to file
        FileWriter myWriter = new FileWriter(MAPS_FILENAME);
        myWriter.write(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(listOfMaps));
        myWriter.close();
    }

    @Override
    public GameState getGameState() {
        return gameState;
    }

    @Override
    public void createNewGame(Map map, Location redFlagLocation, Location blueFlagLocation) throws InvalidStateException {
        gameState = new GameState(map, redFlagLocation, blueFlagLocation);
    }

    @Override
    public Map generateMap(String mapName, int numLocations, double edgeDensity, boolean isBiDirectional) {
        if (numLocations < 2) {
            throw new IllegalArgumentException("the number of locations to be higher than 2");
        }

        if (edgeDensity < 0 || edgeDensity > 1) {
            throw new IllegalArgumentException("edge density must be a value between 0 and 1");
        }

        Random randomGenerate = new Random();

        Map newMap = new Map(mapName);

        // this array will be used to select the source and destination of the edges
        Location[] locations = new Location[numLocations];
        for (int count = 0; count < numLocations; count++) {
            Location newLocation = new Location("n" + count);

            newMap.addLocation(newLocation);
            locations[count] = newLocation;
        }

        // make sure that all nodes have at least one neighbor
        for (Location location : locations) {
            int destinationIndex = randomGenerate.nextInt(locations.length);
            int distance = randomGenerate.nextInt(15) + 1;

            newMap.addStreet(location, locations[destinationIndex], distance);
            if (isBiDirectional) {
                newMap.addStreet(locations[destinationIndex], location, distance);
            }
        }

        int numberOfEdgesToHave = (int) ((numLocations * (numLocations - 1)) * edgeDensity);
        while (newMap.totalDegree() < numberOfEdgesToHave) {
            int sourceIndex = randomGenerate.nextInt(locations.length);
            int destinationIndex = randomGenerate.nextInt(locations.length);
            int distance = randomGenerate.nextInt(15) + 1;

            newMap.addStreet(locations[sourceIndex], locations[destinationIndex], distance);
            if (isBiDirectional) {
                newMap.addStreet(locations[destinationIndex], locations[sourceIndex], distance);
            }
        }

        return newMap;
    }

    @Override
    public String toString() {
        return "GameManagement{" +
                "maps=" + maps +
                '}';
    }
}

