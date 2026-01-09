package pt.ipp.ed.catchTheFlag.game;

import pt.ipp.ed.catchTheFlag.game.bots.Bot;

/**
 * This class represent a bot move in the game.
 *
 * This is helpful to show what is happening on an application implementation.
 */
public class Move {
    /**
     * Bot that did the play.
     */
    private Bot bot;


    /**
     * The type of move that the bot played.
     */
    private MoveType typeOfMove;

    /**
     * New location that the bot went to.
     *
     * This can be null if the bot wasn't able to move during its play.
     */
    private Location newLocation;

    /**
     * Old location where the bot was before the move.
     */
    private Location oldLocation;

    public Move(Bot bot, MoveType typeOfMove) {
        this.bot = bot;
        this.typeOfMove = typeOfMove;
    }

    public Move(Bot bot, Location oldLocation, Location newLocation) {
        this.bot = bot;
        this.typeOfMove = MoveType.MOVE;
        this.oldLocation = oldLocation;
        this.newLocation = newLocation;
    }

    public Bot getBot() {
        return bot;
    }

    public MoveType getTypeOfMove() {
        return typeOfMove;
    }

    public Location getNewLocation() {
        return newLocation;
    }

    public Location getOldLocation() {
        return oldLocation;
    }
}
