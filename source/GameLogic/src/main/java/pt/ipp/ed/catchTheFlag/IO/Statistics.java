package pt.ipp.ed.catchTheFlag.IO;

import pt.ipp.ed.catchTheFlag.interfaces.Statistical;

/**
 * @author xavie
 */
public class Statistics implements Statistical {

    /**
     * statistics description
     */
    protected String description;

    /**
     * statistics value
     */
    protected double value;

    /**
     *
     * @param description the description
     * @param value the value
     */
    public Statistics(String description, double value) {
        this.description = description;
        this.value = value;
    }

    /**
     *
     * @return the description
     */
    @Override
    public String getDescription() {
        return description;
    }

    /**
     *
     * @return the value
     */
    @Override
    public double getValue() {
        return value;
    }

    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @param value the value to set
     */
    public void setValue(double value) {
        this.value = value;
    }
}
