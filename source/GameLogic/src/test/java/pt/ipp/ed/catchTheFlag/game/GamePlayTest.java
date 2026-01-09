package pt.ipp.ed.catchTheFlag.game;

import org.junit.jupiter.api.Test;
import pt.ipp.ed.catchTheFlag.exceptions.InvalidStateException;
import pt.ipp.ed.catchTheFlag.game.bots.BotRandom;

import static org.junit.jupiter.api.Assertions.*;

public class GamePlayTest {
    @Test
    public void ableToStartASimpleGame() throws InvalidStateException {
        GameManager manager = new GameManager();
        assertNull(manager.getGameState());

        // create a new map
        Map map = new Map("test");
        Location locationA = new Location("A");
        Location locationB = new Location("B");
        Location locationC = new Location("C");
        Location locationD = new Location("D");
        Location locationE = new Location("E");

        map.addLocation(locationA);
        map.addLocation(locationB);
        map.addLocation(locationC);
        map.addLocation(locationD);
        map.addLocation(locationE);

        map.addStreet(locationA, locationB, 2);
        map.addStreet(locationA, locationC, 3);
        map.addStreet(locationB, locationD, 1);
        map.addStreet(locationC, locationD, 5);
        map.addStreet(locationC, locationE, 1);
        map.addStreet(locationE, locationD, 2);

        // create a new game
        manager.createNewGame(map, locationA, locationD);
        GameState state = manager.getGameState();
        assertNotNull(state);
        assertNull(state.getWinner());

        // create the players and their bots
        Player redPlayer = new Player(Team.RED);
        redPlayer.addBot(new BotRandom());

        Player bluePlayer = new Player(Team.BLUE);
        bluePlayer.addBot(new BotRandom());
    }
}

