package pt.ipp.ed.catchTheFlag.IO;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import pt.ipp.ed.catchTheFlag.interfaces.Importer;
import pt.ipp.ed.collections.interfaces.UnorderedListADT;
import pt.ipp.ed.collections.list.ArrayUnorderedList;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.Scanner;

/**
 *
 * @param <T>
 * @author xavie
 */
public class Import<T> implements Serializable, Importer<T> {

    private final ObjectMapper obj = new ObjectMapper();
    private final Json json;

    public Import() {
        this.json = new Json(obj);
    }

    /**
     * imports a json file and converts it into a string
     * @param filePath the file path
     * @return return an array of strings
     */
    public UnorderedListADT<T> importFile(String filePath, Class<T> elementType) {
        UnorderedListADT<T> resultList = new ArrayUnorderedList<>();
        try {
            File myObj = new File(filePath);
            Scanner myReader = new Scanner(myObj);
            StringBuilder jsonStringBuilder = new StringBuilder();

            while (myReader.hasNextLine()) {
                jsonStringBuilder.append(myReader.nextLine().trim());
            }

            this.obj.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            if (jsonStringBuilder.length() > 0) {
                System.out.println("JSON Data: " + jsonStringBuilder.toString());
                // Parse the entire JSON string using the Json class
                JsonNode jsonNode = json.parse(jsonStringBuilder.toString());

                // Assuming it's an array, iterate through its elements
                for (JsonNode elementNode : jsonNode) {
                    T element = json.fromJson(elementNode, elementType);
                    resultList.addToRear(element);
                }
            }

            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return resultList;
    }
}
