package pt.ipp.ed.catchTheFlag.game;

/**
 * Type of move that a bot can play.
 */
public enum MoveType {
    /**
     * When the bot actually does a move.
     */
    MOVE,

    /**
     * When the is not able to perform a move due to a road block.
     */
    BLOCKED,
}
