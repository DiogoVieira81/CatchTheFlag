package pt.ipp.ed.catchTheFlag.game;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import pt.ipp.ed.catchTheFlag.game.bots.Bot;
import pt.ipp.ed.catchTheFlag.game.bots.BotDijkstra;
import pt.ipp.ed.catchTheFlag.interfaces.Locator;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.list.LinkedUnorderedList;

/**
 * @author xavie
 */
public class Location implements Locator, Comparable<Location> {
    /**
     * Locations name
     */
    @JsonProperty("name")
    private String name;

    /**
     * Team flag.
     *
     * This is only filled when the team's base.
     */
    @JsonProperty("flag")
    private Team flag;

    /**
     * List of bots on this location.
     *
     * This is a list to contain all the bot in the team's base at the game begging.
     */
    @JsonIgnore
    private UnorderedListADT<Bot> bots = new LinkedUnorderedList<>();


    /**
     * the location's constructor
     * @param name the location's name
     */
    public Location(String name) {
        this.name = name;
    }

    /**
     * getter for the location's name
     * @return the location's name
     */
    public String getName() {
        return name;
    }

    /**
     * setter for the location's name
     * @param name the location's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the list all bots in this location.
     *
     * @return the location's bot
     */
    public UnorderedListADT<Bot> getBots() {
        return bots;
    }

    /**
     * Add a bot to the list of bots on this location.
     *
     * @param bot the location's bot
     */
    public void addBot(Bot bot) {
        this.bots.addToRear(bot);
    }

    /**
     * Remove a bot from this location.
     *
     * @param bot
     * @return
     */
    public Bot removeBot(Bot bot) {
        return this.bots.remove(bot);
    }

    /**
     * Check if this location doesn't have any bots.
     *
     * @return true if is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return bots.isEmpty();
    }

    @Override
    public String toString() {
        return "Location{" +
                "name='" + name + '\'' +
                ", bot=" + bots +
                ", empty=" + isEmpty() +
                '}';
    }

    @Override
    public int compareTo(Location o) {
        return getName().compareTo(o.getName());
    }
}

