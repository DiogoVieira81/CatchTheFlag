package pt.ipp.ed.catchTheFlag.interfaces;

import pt.ipp.ed.catchTheFlag.game.GameState;
import pt.ipp.ed.catchTheFlag.game.Move;

/**
 * Represent a playable bot in the game.
 */
public interface PlayableBot {
    /**
     * Name of the algorithm of this bot.
     *
     * This name will be used to assign a name to the bot.
     *
     * @return
     */
    String algorithmName();

    /**
     * Makes the bot play a turn.
     *
     * This will modify the game state accordingly the implement bot strategy.
     * @param gameState Game state
     */
    Move playTurn(GameState gameState);
}

