package pt.ipp.ed.catchTheFlag.game.bots;

import pt.ipp.ed.catchTheFlag.game.*;
import pt.ipp.ed.catchTheFlag.interfaces.PlayableBot;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.queue.PriorityQueue;

import java.util.Iterator;


public class BotDijkstra extends Bot {
    @Override
    public String algorithmName() {
        return "Dijkstra";
    }


    @Override
    public Move playTurn(GameState gameState) {
        Location rivarFlagLocation;
        if (getOwner().getTeam() == Team.BLUE) {
            rivarFlagLocation = gameState.getRedFlagLocation();
        } else {
            rivarFlagLocation = gameState.getBlueFlagLocation();
        }

        UnorderedListADT<Location> path = gameState.getMap().shortestPath(location, rivarFlagLocation);

        // the first location is the current bot location
        path.removeFirst();

        Location nextLocation = path.first();

        if (nextLocation.isEmpty()) {
            Location oldLocation = location;
            oldLocation.removeBot(this);
            nextLocation.addBot(this);
            this.setLocation(nextLocation);

            return new Move(this, oldLocation, nextLocation);
        }

        return new Move(this, MoveType.BLOCKED);
    }
}

