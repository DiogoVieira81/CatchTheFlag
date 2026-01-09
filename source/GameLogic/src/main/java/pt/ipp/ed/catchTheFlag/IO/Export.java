package pt.ipp.ed.catchTheFlag.IO;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.io.Serializable;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import pt.ipp.ed.catchTheFlag.interfaces.Exporter;

/**
 * @author xavie
 */
public class Export implements Serializable, Exporter {

    private ObjectMapper obj;

    private Json cJson;

    private Object toExport;

    /**
     * Exporter constructor
     * @param objectMapper the objectMapper mapper
     * @param toExport the objectMapper to export
     */
    public Export(ObjectMapper objectMapper, Object toExport) {
        this.obj = objectMapper;
        this.cJson = new Json(obj);
        this.toExport = toExport;
    }

    /**
     * Exporter constructor
     */
    public Export() {
        this.obj = null;
        this.cJson = new Json(obj);
        this.toExport = null;
    }

    @Override
    public String export() throws IOException {
        if (obj == null) {
            throw new IOException("Object is null");
        }

        obj.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        obj.findAndRegisterModules();
        obj.registerModule(new JavaTimeModule());
        JsonNode jsonNode = this.obj.valueToTree(toExport);

        return jsonNode.toPrettyString();
    }
}
