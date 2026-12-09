package FTH.Config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    // Private constructor prevents object creation because all methods are static.
    private ConfigManager() {
    }

    // Stores configuration properties and prevents reassignment of the reference.
    private static final Properties prop = new Properties();

    static {

        // Reads the environment from Maven mvn clean test -Denv=staging defaults to QA when not provided.
        String environment = System.getProperty("env", "qa");
        // Dynamically constructs the configuration resource path 

        String fileName = "config/" + environment + ".properties";

        // Loads the properties file from the classpath.
        try (InputStream file = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            // Stops framework initialization if the configuration file is missing.
            if (file == null) {
                throw new IllegalStateException(
                    "Configuration file not found: " + fileName);
            }

            // Loads key-value pairs into the Properties object.
            prop.load(file);

        } catch (IOException e) {

            // Fails fast if the configuration file cannot be read.
            throw new IllegalStateException(
                "Unable to load configuration: " + fileName, e);
        }
    }

    // Returns a property value as String.
    public static String getProperty(String key) {
        String value = prop.getProperty(key);

        if (value == null) {
            throw new IllegalArgumentException(
                "Configuration property not found: " + key);
        }

        return value;
    }

    // Returns a property value as an integer.
    public static int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }

    // Returns a property value as a boolean.
    public static boolean getBooleanProperty(String key) {
        String value = getProperty(key);

        if (!value.equalsIgnoreCase("true")
                && !value.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException(
                "Invalid boolean value for property: " + key);
        }

        return Boolean.parseBoolean(value);
    }
}
    
    

