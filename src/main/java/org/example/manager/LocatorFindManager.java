package org.example.manager;

import org.example.annotation.FindLocatorBy;
import org.example.config.ConfigurationProcessor;
import org.example.config.UIPropertyLoader;
import org.example.exception.UIException;
import org.example.type.PageElement;
import org.reflections.Reflections;
import org.reflections.scanners.FieldAnnotationsScanner;
import org.reflections.util.ConfigurationBuilder;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LocatorFindManager {

    /**
     * Корневой пакет с элементами.
     */
    public LocatorFindManager() {
        UIPropertyLoader.loadUIConfig();
    }

    private static final String PAGES_PACKAGE = ConfigurationProcessor.getRequiredProperty("pages_directory");

    /**
     * Коллекция элементов.
     */
    private static Map<String, PageElement> locatorsMap = initElements();

    /**
     * Инициализация элементов при старте.
     *
     * @return ELEMENTS
     */
    private static Map<String, PageElement> initElements() {
        try {
            if (PAGES_PACKAGE == null) {
                throw new NullPointerException("initElements() - PAGE_URL is NULL!");
            }

            Map<String, PageElement> tmpLoader = new HashMap<>();
            Reflections reflection = new Reflections(new ConfigurationBuilder()
                    .forPackage(PAGES_PACKAGE)
                    .setScanners(new FieldAnnotationsScanner()));
            Set<Field> fieldSet = reflection.getFieldsAnnotatedWith(FindLocatorBy.class);
            for (Field field : fieldSet) {
                FindLocatorBy annotation = field.getAnnotation(FindLocatorBy.class);
                tmpLoader.put(annotation.value(), (PageElement) field.get(field.getGenericType()));
            }
            return tmpLoader;
        } catch (Exception e) {
            e.printStackTrace();
        }
        throw new UIException("initElements() not find elements!");
    }

    /**
     * Возвращает первый найденных элемента с указанным типом и именем.
     *
     * @param elName имя элемента
     * @return элемент как объект.
     */
    public static PageElement getLocator(String elName) {
        PageElement locator = locatorsMap.get(elName);
        if (locator == null) {
            throw new UIException(
                    String.format("Element '%s' not found!", elName)
            );
        }
        return locator;
    }
}
