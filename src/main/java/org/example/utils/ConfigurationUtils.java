package org.example.utils;

public class ConfigurationUtils {

    public static String getResourcesPath() {
        return System.getProperty("user.dir") + "\\src\\test\\resources";
    }

    public static boolean isConfigSet(String key) {
        String prop = System.getProperty(key);
        return prop != null && !prop.isEmpty();
    }
}
