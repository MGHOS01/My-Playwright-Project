
package Utility;

// Jackson imports
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

// Java imports
import java.io.InputStream;
import java.io.IOException;
import java.util.Map;

public class JsonReader {

    public static Map<String, String> readJson(String fileName) {

        // Object 1: Create ObjectMapper object
        ObjectMapper objectMapper = new ObjectMapper();

        // Object 2: Get the ClassLoader object
        ClassLoader classLoader = JsonReader.class.getClassLoader();

        // Variable 3: Prepare the complete JSON file path
        String resourcePath = "Testdata/" + fileName + ".json";

        // Object 4: Get the JSON file as an InputStream
        InputStream inputStream = classLoader.getResourceAsStream(resourcePath);

        // Check whether the JSON file exists
        if (inputStream == null) {

            throw new RuntimeException(
                    "JSON file not found: " + resourcePath
            );
        }

        try {

            // Object 5: Create TypeReference object
            TypeReference<Map<String, String>> typeReference =
                    new TypeReference<Map<String, String>>() {};

            // Object 6: Read JSON and convert it into a Java Map
// InputStream: This is where my JSON data comes from. It provides access to the file content.
// TypeReference: Convert this JSON data into the specified Java data type.
//readValue(): Performs the actual reading and conversion.
            Map<String, String> jsonData =
                    objectMapper.readValue(inputStream, typeReference);

            // Return the Map containing JSON data
            return jsonData;

        } catch (IOException exception) {

            throw new RuntimeException(
                    "Unable to read JSON file: " + resourcePath,
                    exception
            );

        } finally {

            // Close the InputStream
            try {

                inputStream.close();

            } catch (IOException exception) {

                throw new RuntimeException(
                        "Unable to close JSON file",
                        exception
                );
            }
        }
    }
}
