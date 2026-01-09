package pt.ipp.ed.consoleApp.menu;

/**
 * Class that represents a menu option.
 */
public class MenuOption implements Comparable<MenuOption> {
    /**
     * Option's position
     */
    private  int position;

    /**
     * Option's label
     */
    private String label;

    public MenuOption(int position, String label) {
        this.position = position;
        this.label = label;
    }

    public int getPosition() {
        return position;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public int compareTo(MenuOption o) {
        return position - o.getPosition();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof MenuOption)) {
            return false;
        }

        return ((MenuOption) obj).position == position;
    }
}
