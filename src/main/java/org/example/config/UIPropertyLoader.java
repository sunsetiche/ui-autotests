package org.example.config;

import org.example.utils.ConfigurationUtils;
import org.example.utils.DataFileUtils;

import java.io.File;
import java.util.List;

/**
 * Считывает и загружает конфигурационный файл модуля.
 */
public class UIPropertyLoader {
    private static final String UI_DEFAULT_PROPERTIES_FILE = "ui_env.properties";
    private static final String UI_DEFAULT_CONFIG_KEY = "uiConfigFile";

    public static void loadUIConfig() {
        String configFileName = System.getProperty(UI_DEFAULT_CONFIG_KEY, UI_DEFAULT_PROPERTIES_FILE);
        if (!ConfigurationUtils.isConfigSet(UI_DEFAULT_CONFIG_KEY)
                && !DataFileUtils.checkFileExist(
                ConfigurationUtils.getResourcesPath() +
                        File.separator +
                        UI_DEFAULT_PROPERTIES_FILE)) {
            createDefaultProperties();
        }
        ConfigurationProcessor.setProperty(UI_DEFAULT_CONFIG_KEY, configFileName);
    }

    private static void createDefaultProperties() {
        List<String> value = List.of(
                "stand_url",
                "pages_directory"
        );
        ConfigurationProcessor.createProperties(UI_DEFAULT_PROPERTIES_FILE, value);
    }
}