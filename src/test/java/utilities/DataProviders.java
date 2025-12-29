package utilities;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.testng.annotations.DataProvider;

import java.util.UUID;

public class DataProviders {

    @DataProvider(name = "registerData")
    public Object[][] getRegisterData() {

        JsonArray arr = JsonUtils.readJsonArray("src/test/resources/testdata/registerData.json");

        Object[][] data = new Object[arr.size()][];

        for (int i = 0; i < arr.size(); i++) {
            JsonObject obj = arr.get(i).getAsJsonObject();

            String email = "user" + UUID.randomUUID() + "@test.com";

            data[i] = new Object[]{
                    obj.get("firstName").getAsString(),
                    obj.get("lastName").getAsString(),
                    email,
                    obj.get("password").getAsString()
            };
        }

        return data;
    }
}
