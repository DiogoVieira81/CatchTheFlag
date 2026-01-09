package pt.ipp.ed.catchTheFlag.game.bots;

import pt.ipp.ed.catchTheFlag.game.*;

import java.util.Random;

/**
 * This bot chooses a random location to move to.
 */
public class BotRandom extends Bot {
    @Override
    public String algorithmName() {
        return "Random";
    }

    @Override
    public Move playTurn(GameState gameState) {
        Location[] possibleLocations = gameState.getMap().getNeighbors(location);
        int possibleTries = possibleLocations.length;

        while (possibleTries != 0) {
            possibleTries--;

            int rnd = new Random().nextInt(possibleLocations.length);
            Location choosenLocation = possibleLocations[rnd];
            if (choosenLocation.isEmpty()) {
                Location oldLocation = location;
                oldLocation.removeBot(this);
                choosenLocation.addBot(this);
                this.setLocation(choosenLocation);
                return new Move(this, oldLocation, choosenLocation);
            }
        }

        return new Move(this, MoveType.BLOCKED);
    }
}

