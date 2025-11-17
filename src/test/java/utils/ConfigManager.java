package utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    static final String BASE_PATH = "src/test/resources/tenants/testdata/";
    private static final String DEFAULT_ENV = "qa-tenant2";
    private static Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        String env = System.getProperty("env", "qa-tenant3"); // Default to QA tenant2 if not specified
        String filePath = "src/test/resources/config/" + env + ".properties";

        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            properties.load(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file: " + filePath, e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static JsonObject getJsonObject(String nodeName) {
        try {
            JsonObject root = JsonParser.parseReader(new FileReader(BASE_PATH + "xxDatabaseSetup.json")).getAsJsonObject();
            return root.getAsJsonObject(nodeName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load node: " + nodeName, e);
        }
    }

    public static JsonObject getTestConnectionPayload() {
        return getJsonObject("testConnection").getAsJsonObject("payload");
    }

    public static JsonObject getTestConnectionExpected() {
        return getJsonObject("testConnection").getAsJsonObject("expected");
    }

    public static JsonObject getExpectedConfiguration() {
        return getJsonObject("expectedConfiguration");
    }

    public static JsonArray getExpectedMacrosArray() {
        return getJsonObject("getMacros").getAsJsonArray("expected");
    }
}
