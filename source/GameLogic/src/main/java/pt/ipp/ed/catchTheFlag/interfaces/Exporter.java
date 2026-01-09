package pt.ipp.ed.catchTheFlag.interfaces;

import java.io.IOException;

/**
 * @author xavie
 */
public interface Exporter {

    /**
     * exports a string representation of json data
     * @return a string representation of json data
     * @throws IOException
     */
    public String export() throws IOException;
}
