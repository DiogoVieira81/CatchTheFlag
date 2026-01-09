package pt.ipp.ed.catchTheFlag.game;

import pt.ipp.ed.catchTheFlag.exceptions.InvalidStateException;
import pt.ipp.ed.catchTheFlag.exceptions.TurnLimitException;
import pt.ipp.ed.catchTheFlag.game.bots.Bot;
import pt.ipp.ed.collections.graph.Network;
import pt.ipp.ed.collections.interfaces.NetworkADT;
import pt.ipp.ed.collections.interfaces.QueueADT;
import pt.ipp.ed.collections.queue.LinkedQueue;

import java.util.Random;

public class GameState {
    /**
     * Limit of turns that a game can reach.
     */
    private final int TURN_LIMIT = 50;

    private Map map;

    private Location redFlagLocation;

    private Location blueFlagLocation;

    private QueueADT<Player> players = new LinkedQueue<>();

    private boolean isRunning = false;

    private Player winner;

    private int currentTurn = 0;

    public GameState(Map map, Location redFlagLocation, Location blueFlagLocation) throws InvalidStateException {
        // both flag locations should be present
        if (redFlagLocation == null || blueFlagLocation == null) {
            throw new InvalidStateException("both flag location need to be set");
        }

        this.map = map;
        this.redFlagLocation = redFlagLocation;
        this.blueFlagLocation = blueFlagLocation;
    }

    /**
     * Get the game map.
     *
     * @return returns the game map currently under play.
     */
    public Map getMap() {
        return this.map;
    }

    /**
     * Get the red flag location on the map.
     *
     * @return red flag location
     */
    public Location getRedFlagLocation() {
        return this.redFlagLocation;
    }

    /**
     * Get the blue flag location on the map.
     *
     * @return blue flag location
     */
    public Location getBlueFlagLocation() {
        return this.blueFlagLocation;
    }

    /**
     * Get the winner.
     *
     * @return null means that there is no winner
     */
    public Player getWinner() {
        return winner;
    }

    /**
     * Check if there is a winner for the current game.
     *
     * @return
     */
    public boolean hasWinner() throws InvalidStateException {
        if (!isRunning) {
            throw new InvalidStateException("the game needs to be running");
        }

        return winner != null;
    }

    /**
     * Get the next player to play.
     *
     * @return next player to play.
     */
    Player nextPlayer() {
        return this.players.dequeue();
    }

    public Location getPlayerFlagLocation(Player player) {
        if (player.getTeam() == Team.BLUE) {
            return blueFlagLocation;
        } else {
            return redFlagLocation;
        }
    }

    /**
     * Allow to add back the player when their turn ends.
     *
     * @param player player to added to the game.
     */
    public void addPlayer(Player player) throws InvalidStateException {
        // players should have at least one bot to be able to play
        if (player.getBots().isEmpty()) {
            throw new InvalidStateException("player is required to have at least one bot");
        }

        this.players.enqueue(player);

        // set the right location for all the bots
        Location flagLocation = getPlayerFlagLocation(player);

        QueueADT<Bot> bots = player.getBots();
        for (int count = bots.size(); count > 0; count--) {
            // set the bot location, so it is aware where it is
            Bot bot = bots.dequeue();
            bot.setLocation(flagLocation);
            bots.enqueue(bot);

            // put the bot on the map
            flagLocation.addBot(bot);
        }
    }

    /**
     * Start a new game by resetting the internal state.
     *
     * @throws InvalidStateException happens when we don't have two players.
     */
    public void startNewGame() throws InvalidStateException {
        // we need two players to start the game
        if (players.size() != 2) {
            throw new InvalidStateException("it is required two players to start a new game");
        }

        // make a random rotation on the player to choose a random starter
        Random random = new Random();
        for (int rotationCount = random.nextInt(2); rotationCount> 0; rotationCount--) {
            players.enqueue(players.dequeue());
        }

        winner = null;
        isRunning = true;
        currentTurn = 0;
    }

    public Move playNextTurn() throws InvalidStateException, TurnLimitException {
        // TODO: adicionar if para verificar se ja foi encontrado um vencedor

        // Check if reach to the turn limit
        // TODO: convert to a better exception
        if (currentTurn == TURN_LIMIT) {
            throw new TurnLimitException("turn limit reached");
        }

        currentTurn++;

        // get the next player and their next bot
        Player player = nextPlayer();
        Bot bot = player.nextBot();

        Move move = bot.playTurn(this);

        // add the bot and player back to their queues.
        // it is important to not use the "addBot" method to avoid generating a new bot name
        player.getBots().enqueue(bot);
        players.enqueue(player);

        // Check if there is a winner for the game
        if (player.getTeam() == Team.BLUE && redFlagLocation.equals(move.getNewLocation())) {
            winner = player;
        } else if (player.getTeam() == Team.RED && blueFlagLocation.equals(move.getNewLocation())) {
            winner = player;
        }

        return move;
    }
}
