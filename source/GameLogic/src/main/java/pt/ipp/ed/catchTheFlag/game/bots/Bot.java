package pt.ipp.ed.catchTheFlag.game.bots;

import pt.ipp.ed.catchTheFlag.game.Location;
import pt.ipp.ed.catchTheFlag.game.Player;
import pt.ipp.ed.catchTheFlag.interfaces.PlayableBot;

public abstract class Bot implements PlayableBot {
    /**
     * the bots name
     */
    private String name;

    /**
     * the bot's assigned player
     */
    private Player owner;

    /**
     * Current bot location.
     */
    protected Location location;

    /**
     * the bot's name
     * @return the bot's name
     */
    public String getName() {
        return name;
    }

    /**
     * setter for the bot's name
     * @param name the bot's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Set bot location.
     *
     * @param location new bot location
     */
    public void setLocation(Location location) {
        this.location = location;
    }

    /**
     * getter for the assigned player
     *
     * @return the player
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Set the bot owner.
     *
     * @param owner bot owner
     */
    public void setOwner(Player owner) {
        this.owner = owner;

        generateBotName();
    }

    /**
     * Generate unique name for the bot.
     */
    protected void generateBotName() {
        name = owner.getTeam().name() + " " + algorithmName() + " " + owner.getBots().size();
    }

    @Override
    public String toString() {
        return "Bot{" +
                "name='" + name + '\'' +
                '}';
    }
}

