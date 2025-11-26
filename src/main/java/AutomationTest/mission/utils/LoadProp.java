package AutomationTest.mission.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class LoadProp {

    private static final String FILE_NAME = "config.properties"; // adjust to your actual file
    private final Properties properties = new Properties();

    public LoadProp() {
        try (InputStream input = LoadProp.class.getClassLoader().getResourceAsStream(FILE_NAME)) {
            if (input == null) {
                throw new RuntimeException("Unable to find " + FILE_NAME);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + FILE_NAME, e);
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
