package pt.ipp.ed.consoleApp;

import pt.ipp.ed.catchTheFlag.exceptions.InvalidStateException;
import pt.ipp.ed.catchTheFlag.game.*;
import pt.ipp.ed.catchTheFlag.game.bots.BotDijkstra;
import pt.ipp.ed.catchTheFlag.game.bots.BotRandom;
import pt.ipp.ed.consoleApp.menu.MainMenu;

public class Main {
    public static void main(String[] args) {
        (new MainMenu()).run();
    }
}
