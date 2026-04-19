package org.example.manager;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.example.config.UIPropertyLoader;
import org.openqa.selenium.By;
import com.codeborne.selenide.Driver;
import org.openqa.selenium.WebElement;

public class ConditionManager {

    public ConditionManager() { UIPropertyLoader.loadUIConfig(); }

    public static Condition cssValueMatch(final String property, final String value) {
        return new Condition("cssValueMatch") {
            @Override
            public boolean apply(Driver driver, WebElement webElement) {
                String cssValue = webElement.getCssValue(property);
                return cssValue.equals(value);
            }

            @Override
            public String actualValue(Driver driver, WebElement element) { return element.getCssValue(property); }
        };
    }

    public static Condition attributeMatch(final String property, final String value) {
        return new Condition("attributeMatch") {
            @Override
            public boolean apply(Driver driver, WebElement webElement) {
                return webElement.getAttribute(property)
                        .equals(value);
            }

            @Override
            public String actualValue(Driver driver, WebElement element) { return element.getAttribute(property); }
        };
    }

    public static Condition amountMoreThan(final int number, By elName) {
        return new Condition("amountMoreThan") {
            @Override
            public boolean apply(Driver driver, WebElement webElement) { return Selenide.$$(elName).size() > number; }

            @Override
            public String actualValue(Driver driver, WebElement element) {
                return Integer.toString(Selenide.$$(elName).size());
            }
        };
    }
}