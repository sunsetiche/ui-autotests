package org.example.config;

import org.example.exception.EnvArgumentException;
import org.example.exception.EnvFileException;
import org.example.utils.ConfigurationUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Logger;

public class ConfigurationProcessor {
    private static final Properties properties = new Properties();
    private static final Logger logger = Logger.getLogger(ConfigurationProcessor.class.getName());

    private static void loadProperties(String fileName) {
        try (InputStream input = ConfigurationProcessor.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input != null) {
                properties.load(input);
            } else {
                throw new EnvFileException("Не найден файл настроек '" + fileName + "'\nУбедитесь, что '" + fileName + "' находится ...");
            }
        } catch (IOException e) {
            throw new EnvFileException("Проблемы считывания *.properties " + fileName, e);
        }
    }

    public static Set<Map.Entry<Object, Object>> getPropertiesBody() { return properties.entrySet(); }

    public static String getRequiredProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new EnvArgumentException("Не задано значение '" + key + "' в файле конфигурации");
        }
        return value;
    }

    public static String getOptionalProperty(String key) { return properties.getProperty(key); }

    public static void overrideProperty(String configKeyName, String fileName) {
        installProperty(configKeyName, fileName);
    }

    public static void setProperty(String configKeyName, String fileName) {
        if (!ConfigurationUtils.isConfigSet(configKeyName)) {
            installProperty(configKeyName, fileName);
        }
    }

    private static void installProperty(String configKeyName, String fileName) {
        loadProperties(fileName);
        System.setProperty(configKeyName, fileName);
        logger.info("Загружен файл конфигурации " + "\"" + fileName + "\"");
    }

    public static void changeRuntimePropertyValue(String key, String value) { properties.setProperty(key, value); }

    public static void createProperties(String fileName, List<String> value) {
        String resourcesPath = ConfigurationUtils.getResourcesPath();

        File file = new File(resourcesPath, fileName);
        StringBuilder propertiesContent = new StringBuilder("#Default " + fileName + "\n" + "#example_name=value" + "\n");
        for (String i : value) {
            propertiesContent.append(i).append("\n");
        }

        try {
            Files.writeString(Paths.get(file.toURI()), propertiesContent.toString());
        } catch (IOException e) {
            throw new EnvFileException("Ошибка при создании файла конфигурации " + fileName, e);
        }
        logger.info("Конфигурация не обнаружена\n" +
                "----- Создан шаблон конфигурации " + "\"" + fileName + "\" -----\n"
                + "по пути " + "\"" + file.getAbsolutePath() + "\"");
    }
}
