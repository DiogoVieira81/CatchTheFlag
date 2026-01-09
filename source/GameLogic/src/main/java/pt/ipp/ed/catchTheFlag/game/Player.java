package pt.ipp.ed.catchTheFlag.game;

import pt.ipp.ed.catchTheFlag.game.bots.Bot;
import pt.ipp.ed.catchTheFlag.interfaces.Playable;
import pt.ipp.ed.collections.interfaces.QueueADT;
import pt.ipp.ed.collections.queue.LinkedQueue;

/**
 * @author xavie
 */
public class Player implements Playable {
    Team team;

    QueueADT<Bot> bots;


    /**
     * the player's constructor
     */
    public Player(Team team) {
        this.team = team;
        this.bots = new LinkedQueue<>();
    }

    public Team getTeam() {
        return team;
    }

    public QueueADT<Bot> getBots() {
        return bots;
    }

    @Override
    public Bot nextBot() {
        return this.bots.dequeue();
    }

    @Override
    public void addBot(Bot bot) {
        bot.setOwner(this);

        this.bots.enqueue(bot);
    }


    @Override
    public String toString() {
        return "Player{" +
                "team=" + team +
                '}';
    }
}

