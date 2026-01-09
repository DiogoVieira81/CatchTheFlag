package pt.ipp.ed.catchTheFlag.game;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.ed.catchTheFlag.exceptions.UnableToParseMapsException;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class MapImportExportTest {
    GameManager gameManager;

    @BeforeEach
    void setupTest() {
        gameManager = new GameManager();
    }

    @AfterEach
    void cleanUpTest() {
        File file = new File("maps.json");
        file.delete();
    }

    @Test
    void importExportMaps() throws IOException, UnableToParseMapsException {
        Map simpleMap = new Map("simple");
        Location lixa = new Location("Lixa");
        Location felgueiras = new Location("Felgueiras");
        simpleMap.addLocation(lixa);
        simpleMap.addLocation(felgueiras);
        simpleMap.addStreet(lixa, felgueiras, 5);

        Map simpleMap2 = new Map("simple2");

        gameManager.addMap(simpleMap);
        gameManager.addMap(simpleMap2);

        gameManager.exportMaps();

        // create a new game manager to clean all the maps, this is the easiest way
        gameManager = new GameManager();

        gameManager.importMaps();

        UnorderedListADT<Map> maps = gameManager.getMaps();
        assertEquals(2, maps.size());

        // this first map has two locations and a street between them
        Map map = maps.removeFirst();
        assertEquals("simple", map.getName());
        assertEquals(2, map.getLocations().length);
        Location[] locations = map.getLocations();
        assertEquals("Lixa", locations[0].getName());
        assertEquals("Felgueiras", locations[1].getName());
        assertEquals(1, map.getNeighbors(locations[0]).length);

        // simple2 is an empty map
        map = maps.removeFirst();
        assertEquals("simple2", map.getName());
        assertEquals(0, map.getLocations().length);
    }
}
