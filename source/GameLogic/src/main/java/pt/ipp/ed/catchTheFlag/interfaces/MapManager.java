package pt.ipp.ed.catchTheFlag.interfaces;

import com.fasterxml.jackson.core.JsonProcessingException;
import pt.ipp.ed.catchTheFlag.exceptions.InvalidStateException;
import pt.ipp.ed.catchTheFlag.exceptions.UnableToParseMapsException;
import pt.ipp.ed.catchTheFlag.game.GameState;
import pt.ipp.ed.catchTheFlag.game.Location;
import pt.ipp.ed.catchTheFlag.game.Map;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;

import java.io.FileNotFoundException;
import java.io.IOException;

public interface MapManager {

    /**
     * adds a map to game
     * @param map the map to add
     * @return true if the map was added successfully, false otherwise
     */
    boolean addMap(Map map);

    /**
     * removes a map from the game
     * @param name the id of the map to remove
     */
    void removeMap(String name);

    /**
     * lists all the maps in the game
     * @return a list of all the maps in the game
     */
    UnorderedListADT<Map> getMaps();

    /**
     * imports maps from a json file
     */
    void importMaps() throws FileNotFoundException, JsonProcessingException, UnableToParseMapsException;

    /**
     * exports all the maps in the game to a json file
     * @throws IOException
     */
    void exportMaps() throws IOException;

    /**
     * Get current game state.
     *
     * This is null when there is no game happening.
     *
     * @return
     */
    GameState getGameState();

    /**
     * Start a new game given a map and the flags locations.
     *
     * @param map
     */
    void createNewGame(Map map, Location redFlagLocation, Location blueFlagLocation) throws InvalidStateException;

    /**
     * Generate a new map based on the given parameters.
     *
     * @param mapName
     * @param numLocations
     * @param edgeDensity
     * @param isBiDirectional
     * @return
     */
    Map generateMap(String mapName, int numLocations, double edgeDensity, boolean isBiDirectional);
}

