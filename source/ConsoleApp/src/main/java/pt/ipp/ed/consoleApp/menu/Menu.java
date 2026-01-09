package pt.ipp.ed.consoleApp.menu;

import pt.ipp.ed.collections.interfaces.OrderedListADT;
import pt.ipp.ed.collections.list.LinkedOrderedList;

import java.util.Scanner;

/**
 * Allow to create a simple console menu.
 */
public abstract class Menu {
    private String title;

    private OrderedListADT<MenuOption> options = new LinkedOrderedList<>();

    public Menu(String title) {
        this.title = title;
    }

    protected void addOption(int position, String label) {
        options.add(new MenuOption(position, label));
    }

    protected void printMenu() {
        StringBuilder builder = new StringBuilder();

        // print the menu title and create a line with the size of the title
        builder.append(title);
        builder.append('\n');
        builder.append("-".repeat(title.length()));
        builder.append('\n');

        for (MenuOption option: options) {
            builder.append(option.getPosition());
            builder.append(" - ");
            builder.append(option.getLabel());
            builder.append('\n');
        }

        System.out.println(builder.toString());
    }

    protected MenuOption chooseOption() {
        printMenu();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Chose your option: ");
            int optionNumber = scanner.nextInt();

            for (MenuOption option: options) {
                if (option.getPosition() == optionNumber) {
                    return option;
                }
            }

            System.out.println("Invalid option selected");
        }
    }

    /**
     * Method to call to run the menu.
     *
     * Inside this method is where the logic should reside.
     */
    public abstract void run();
}
