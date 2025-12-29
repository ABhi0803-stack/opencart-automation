package utilities;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.FileReader;

public class JsonUtils {

    public static JsonArray readJsonArray(String path) {
        try {
            FileReader reader = new FileReader(path);
            return JsonParser.parseReader(reader).getAsJsonArray();
        } catch (Exception e) {
            throw new RuntimeException("Unable to read JSON: " + path);
        }
    }
}
