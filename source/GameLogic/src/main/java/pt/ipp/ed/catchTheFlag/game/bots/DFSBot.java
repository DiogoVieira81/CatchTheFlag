package pt.ipp.ed.catchTheFlag.game.bots;

import pt.ipp.ed.catchTheFlag.game.GameState;
import pt.ipp.ed.catchTheFlag.game.Location;
import pt.ipp.ed.catchTheFlag.game.Move;
import pt.ipp.ed.catchTheFlag.game.MoveType;
import pt.ipp.ed.collections.interfaces.StackADT;

import java.util.Iterator;

public class DFSBot extends Bot {
    @Override
    public String algorithmName() {
        return "DFS";
    }

    @Override
    public Move playTurn(GameState gameState) {
        Iterator<Location> it = gameState.getMap().iteratorDFS(location);
        // discard itself in order to get the next location
        it.next();

        if (!it.hasNext()) {
            return new Move(this, MoveType.BLOCKED);
        }

        Location nextLocation = it.next();

        if (nextLocation.isEmpty()) {
            Location oldLocation = location;
            oldLocation.removeBot(this);
            nextLocation.addBot(this);
            setLocation(nextLocation);

            return new Move(this, oldLocation, nextLocation);
        }

        return new Move(this, MoveType.BLOCKED);
    }
}
