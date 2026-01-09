package pt.ipp.ed.consoleApp.menu;

import pt.ipp.ed.catchTheFlag.exceptions.ElementNotFoundException;
import pt.ipp.ed.catchTheFlag.exceptions.InvalidStateException;
import pt.ipp.ed.catchTheFlag.exceptions.TurnLimitException;
import pt.ipp.ed.catchTheFlag.exceptions.UnableToParseMapsException;
import pt.ipp.ed.catchTheFlag.game.*;
import pt.ipp.ed.catchTheFlag.game.bots.Bot;
import pt.ipp.ed.catchTheFlag.game.bots.BotDijkstra;
import pt.ipp.ed.catchTheFlag.game.bots.BotRandom;
import pt.ipp.ed.catchTheFlag.game.bots.DFSBot;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.list.ArrayUnorderedList;
import pt.ipp.ed.consoleApp.Utils;

import java.io.FileNotFoundException;
import java.io.IOException;

public class MainMenu extends Menu {
    GameManager manager = new GameManager();

    public MainMenu() {
        super("Catch the Flag");

        addOption(1, "Manage maps");
        addOption(2, "Play a new game");
        addOption(3, "Exit");
    }

    @Override
    public void run() {
        boolean isExitOption = false;

        loadMaps();

        while (!isExitOption) {
            MenuOption option = chooseOption();
            switch (option.getPosition()) {
                case 1:
                    (new ManageMapMenu(manager)).run();
                    break;
                case 2:
                    playGame();
                    break;
                case 3:
                    isExitOption = true;
                    break;
            }
        }

        try {
            manager.exportMaps();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Load existing maps if any.
     */
    private void loadMaps() {
        try {
            manager.importMaps();
        } catch (FileNotFoundException e) {
            // ignore, this means that there is no file to import
        } catch (UnableToParseMapsException e) {
            System.err.println("impossible to parse the maps file; delete it and try again");
            System.exit(1);
        }
    }

    private void playGame() {
        System.out.println("List of available maps:");
        for (Map map : manager.getMaps()) {
            System.out.println("- " + map.getName());
        }

        // ask the user the map that their want to play
        Map map;
        try {
            String mapName = Utils.getString("Choose map to play?");
            map = manager.findMapByName(mapName);
        } catch (ElementNotFoundException e) {
            System.out.println("The chosen map does not exist.");
            return;
        }

        // ask which player the location of their flags
        System.out.println("Map locations:");
        for (Location location : map.getLocations()) {
            System.out.println("- " + location.getName());
        }

        String redFlagLocationName = Utils.getString("Location for the RED flag:");
        Location redFlagLocation = map.getLocationByName(redFlagLocationName);

        String blueFlagLocationName = Utils.getString("Location for the BLUE flag:");
        Location blueFlagLocation = map.getLocationByName(blueFlagLocationName);

        // Start a new game
        try {
            manager.createNewGame(map, redFlagLocation, blueFlagLocation);
        } catch (InvalidStateException e) {
            System.err.println(e.getMessage());
            return;
        }

        GameState gameState = manager.getGameState();

        // create red player
        Player redPlayer = new Player(Team.RED);
        for (Bot bot: createBots(Team.RED)) {
            redPlayer.addBot(bot);
        }

        // create blue player
        Player bluePlayer = new Player(Team.BLUE);
        for (Bot bot: createBots(Team.BLUE)) {
            bluePlayer.addBot(bot);
        }

        // add the two player to the game
        try {
            gameState.addPlayer(redPlayer);
            gameState.addPlayer(bluePlayer);
        } catch (InvalidStateException e) {
            System.err.println(e.getMessage());
            return;
        }

        // start the game
        try {
            gameState.startNewGame();
        } catch (InvalidStateException e) {
            System.err.println(e.getMessage());
            return;
        }


        try {
            while (!gameState.hasWinner()) {
                Move move = gameState.playNextTurn();

                if (move.getTypeOfMove() == MoveType.BLOCKED) {
                    System.out.println("The bot (" + move.getBot().getName() + ") was not able to move!");
                } else {
                    System.out.println("The bot (" + move.getBot().getName() + ") moved from " + move.getOldLocation().getName() + " to " + move.getNewLocation().getName());
                }
            }
        } catch (InvalidStateException e) {
            System.err.println(e.getMessage());
            return;
        } catch (TurnLimitException e) {
            System.out.println("Limit of turns reached; no winner found!");
            return;
        }

        System.out.println("The winner is " + gameState.getWinner().getTeam().name() + " team");
    }

    private UnorderedListADT<Bot> createBots(Team team) {
        int numberOfBots = Utils.getInteger("Number of bots for team " + team.name() + ":");
        UnorderedListADT<Bot> bots = new ArrayUnorderedList<>(numberOfBots);

        for (int count = 0; count < numberOfBots; count++) {
            System.out.println("Available algorithms:");
            System.out.println("1 - Dijkstra");
            System.out.println("2 - Random");
            System.out.println("3 - DFS");

            int option = Utils.getInteger("Algorithm to user on bot " + count + ":");

            switch (option) {
                case 1:
                    bots.addToRear(new BotDijkstra());
                    break;
                case 2:
                    bots.addToRear(new BotRandom());
                    break;
                case 3:
                    bots.addToRear(new DFSBot());
                    break;
            }
        }

        return bots;
    }
}
