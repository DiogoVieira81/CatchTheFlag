package pt.ipp.ed.catchTheFlag.interfaces;


import pt.ipp.ed.collections.interfaces.UnorderedListADT;

/**
 * @author Joaquim
 */
public interface Importer<T> {

    /**
     * imports a json file and converts it into a string
     * @param filePath the file path
     * @return return an array of strings
     */
    public UnorderedListADT<T> importFile(String filePath, Class<T> elementType);

}
