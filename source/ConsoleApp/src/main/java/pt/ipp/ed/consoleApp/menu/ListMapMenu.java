package pt.ipp.ed.consoleApp.menu;

import pt.ipp.ed.catchTheFlag.game.GameManager;
import pt.ipp.ed.catchTheFlag.game.Location;
import pt.ipp.ed.catchTheFlag.game.Map;

public class ListMapMenu extends Menu{
    GameManager manager;

    public ListMapMenu(GameManager manager) {
        super("List Map");

        this.manager = manager;
    }

    @Override
    public void run() {
        boolean isBackOption = false;

        // add each map as an option
        int count = 1;
        for (Map map: manager.getMaps()) {
            addOption(count++, map.getName());
        }
        addOption(0, "Back");

        while (!isBackOption) {
            System.out.println("List of existing maps:");
            MenuOption option = chooseOption();

            if (option.getPosition() == 0) {
                isBackOption = true;
            } else {
                Map mapToPrint = manager.findMapByName(option.getLabel());
                printMap(mapToPrint);
            }
        }
    }

    protected void printMap(Map map) {
        if (map.isEmpty()) {
            System.out.println("Invalid empty map!");
            return;
        }

        StringBuilder builder = new StringBuilder();

        // print locations
        builder.append("Locations\n");
        builder.append("---------\n");

        for (Location location: map.getLocations()) {
            builder.append(location.getName());
            builder.append("\n");
        }
        builder.append("\n\n");

        // print edges
        builder.append("Source\tDestination\tDistance\n");
        for (Location sourceLocation: map.getLocations()) {
            for (Location destinationLocation: map.getNeighbors(sourceLocation)) {
                builder.append(sourceLocation.getName());
                builder.append("\t");
                builder.append(destinationLocation.getName());
                builder.append("\t");
                builder.append(map.getEdgeWeight(sourceLocation, destinationLocation));
                builder.append("Km\n");
            }
        }
        builder.append("\n\n");

        System.out.println(builder.toString());
    }
}
