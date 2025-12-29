package utilities;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static Properties getProperties() {

        if (prop == null) {
            prop = new Properties();
            try {
                FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
                prop.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Could not load config.properties file");
            }
        }

        return prop;
    }

    public static String get(String key) {
        return getProperties().getProperty(key);
    }
}