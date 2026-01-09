package pt.ipp.ed.catchTheFlag.IO;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;

/**
 * @author xavie
 */
public class Json {

    private ObjectMapper obj;

    /**
     * CJson contructor
     *
     * @param obj
     */
    public Json(ObjectMapper obj) {
        this.obj = obj;
    }

    /**
     * converts a jsonString into a json object
     *
     * @param jsonString the string to input
     * @return a jsonObject
     * @throws IOException
     */
    protected JsonNode parse(String jsonString) throws IOException {
        return obj.readTree(jsonString);
    }

    /**
     * converts a json file into a json Object
     *
     * @param jsonString
     * @throws IOException
     */
    protected void fromJSON(String jsonString) throws IOException {
        JsonNode node = parse(jsonString);
    }

    /**
     * converts a jsonObject to an object of specific class
     *
     * @param <A>
     * @param node the json Object
     * @param clazz the classe of the converted object
     * @return the object
     * @throws JsonProcessingException
     */
    protected <A> A fromJson(JsonNode node, Class<A> clazz) throws JsonProcessingException {
        return obj.treeToValue(node, clazz);
    }

    /**
     * converts an object to a json object
     *
     * @param o the object
     * @return the json object
     */
    protected JsonNode toJson(Object o) {
        return obj.valueToTree(o);
    }

    /**
     * converts a json object to a json string
     *
     * @param node the json object
     * @return the json string representation
     * @throws JsonProcessingException
     */
    protected String stringify(JsonNode node) throws JsonProcessingException {
        return prettyPrint(node);
    }

    /**
     * converts a json object to a json string (indented)
     *
     * @param node the json object
     * @return the json string representation
     * @throws JsonProcessingException
     */
    private String prettyPrint(JsonNode node) throws JsonProcessingException {
        ObjectWriter objWriter = obj.writer();

        objWriter = objWriter.with(SerializationFeature.INDENT_OUTPUT);

        return objWriter.writeValueAsString(node);
    }
}
