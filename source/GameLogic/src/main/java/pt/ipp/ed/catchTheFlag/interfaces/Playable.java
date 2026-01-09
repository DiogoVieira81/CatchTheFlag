package pt.ipp.ed.catchTheFlag.interfaces;

import pt.ipp.ed.catchTheFlag.game.bots.Bot;

/**
 * @author xavie
 */
public interface Playable {
    /**
     * Get next bot to play.
     *
     * @return
     */
    Bot nextBot();

    /**
     * Allow to enqueue the bot on the queue after its move.
     *
     * @param bot
     */
    void addBot(Bot bot);
}
