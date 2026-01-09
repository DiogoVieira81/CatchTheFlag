package pt.ipp.ed.consoleApp.menu;

import pt.ipp.ed.catchTheFlag.exceptions.ElementNotFoundException;
import pt.ipp.ed.catchTheFlag.game.GameManager;
import pt.ipp.ed.catchTheFlag.game.Map;
import pt.ipp.ed.consoleApp.Utils;

public class ManageMapMenu extends Menu {
    GameManager manager;

    public ManageMapMenu(GameManager manager) {
        super("Manage maps");

        this.manager = manager;

        addOption(1, "Generate new map");
        addOption(2, "Create map");
        addOption(3, "List maps");
        addOption(4, "Remove map");
        addOption(5, "Back");
    }

    @Override
    public void run() {
        boolean isBackOption = false;

        while (!isBackOption) {
            switch (chooseOption().getPosition()) {
                case 1:
                    generateNewMap();
                    break;
                case 3:
                    (new ListMapMenu(manager)).run();
                    break;
                case 4:
                    deleteMaps();
                    break;
                case 5:
                    isBackOption = true;
                    break;
            }
        }
    }

    private void generateNewMap() {
        String mapName = Utils.getString("Name for the map:");
        int locationsAmount = Utils.getInteger("Number of location to be generated:");
        double edgeDensity = Utils.getDouble("Edge density:");
        boolean isBidirectional = Utils.getBoolean("Is map bi-directional?");

        Map newMap = manager.generateMap(mapName, locationsAmount, edgeDensity, isBidirectional);
        // TODO: print the generated map and ask the user if wants to generate another
        manager.addMap(newMap);

        System.out.println("The map was generated and added to the list of existing maps.");
    }

    private void deleteMaps() {
        System.out.println("List of existing maps:");
        for (Map map: manager.getMaps()) {
            System.out.println("- " + map.getName());
        }

        String mapNameToRemove = Utils.getString("Name of the map to be removed:");

        try {
            manager.removeMap(mapNameToRemove);
            System.out.println("Map removed.");
        } catch (ElementNotFoundException e) {
            System.out.println("The given map does not exist.");
        }
    }
}
