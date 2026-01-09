package pt.ipp.ed.catchTheFlag.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameManagerTest {
    GameManager gameManager;

    @BeforeEach
    void setUp() {
        gameManager = new GameManager();
    }

    @Test
    void addMap() {
        assertTrue(gameManager.addMap(new Map("test")));
    }

    @Test
    void removeMap() {
        gameManager.addMap(new Map("simple"));
        gameManager.addMap(new Map("simple2"));
        gameManager.addMap(new Map("simple3"));

        gameManager.removeMap("simple");
        gameManager.removeMap("simple2");
        gameManager.removeMap("simple3");

        assertTrue(gameManager.getMaps().isEmpty());
    }

    @Test
    void listMaps() {
        gameManager.addMap(new Map("simple"));
        gameManager.addMap(new Map("simple2"));
        gameManager.addMap(new Map("simple3"));

        assertFalse(gameManager.getMaps().isEmpty());

        gameManager.removeMap("simple");
        gameManager.removeMap("simple2");
        gameManager.removeMap("simple3");

        assertTrue(gameManager.getMaps().isEmpty());
    }
}