
package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class JsonReader {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<Map<String, String>> readJson(String fileName) {

        try (InputStream input = JsonReader.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException(
                        "JSON file not found: " + fileName
                );
            }

            return mapper.readValue(
                    input,
                    new TypeReference<List<Map<String, String>>>() {}
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to read JSON file: " + fileName, e
            );
        }
    }
}

