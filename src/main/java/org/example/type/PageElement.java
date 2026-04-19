package org.example.type;

import com.codeborne.selenide.Condition;
import org.example.manager.ConditionManager;
import org.example.manager.LocatorFindManager;


import static com.codeborne.selenide.Selenide.$x;

public class PageElement {

    private String locator;

    public PageElement(String pageElementLocator) {
        locator = pageElementLocator;
    }

    public static PageElement getElement(String name) {
        return LocatorFindManager.getLocator(name);
    }

    public String getCssValue(String cssProperty) { return $x(locator).getCssValue(cssProperty); }

    public String getText() { return $x(locator).text(); }

    public String getCustomText(int val1, int val2) {
        return $x(locator).shouldBe(Condition.enabled).shouldBe(Condition.exist).getText().substring(val1, val2);
    }

    public String getCustomTextWithRegExp() {
        return $x(locator).shouldBe(Condition.enabled).shouldBe(Condition.exist).getText().replaceAll("\\D+", "");
    }

    public PageElement modifyXpathLocator(String... name) {
        return new PageElement(String.format(locator, name));
    }

    public PageElement click() {
        $x(locator).shouldBe(Condition.enabled).shouldBe(Condition.exist).click();
        return this;
    }

    public PageElement doubleClick() {
        $x(locator).shouldBe(Condition.enabled).shouldBe(Condition.exist).doubleClick();
        return this;
    }

    public PageElement hover() {
        $x(locator).hover();
        return this;
    }

    public PageElement shouldNotBeVisible() {
        $x(locator).shouldNotBe(Condition.visible);
        return this;
    }

    public PageElement shouldNotExist() {
        $x(locator).shouldNot(Condition.exist);
        return this;
    }

    public PageElement shouldBeAvailable() {
        $x(locator).shouldBe(Condition.visible).shouldBe(Condition.enabled);
        return this;
    }

    public PageElement shouldCssValueMatch(String property, String value) {
        $x(locator).shouldHave(ConditionManager.cssValueMatch(property, value));
        return this;
    }

    public PageElement shouldNotCssValueMatch(String property, String value) {
        $x(locator).shouldNotHave(ConditionManager.cssValueMatch(property, value));
        return this;
    }

    public PageElement shouldAttributeMatch(String value, String attrName) {
        $x(locator).shouldHave(ConditionManager.attributeMatch(attrName, value));
        return this;
    }

    public PageElement scrollTo() {
        $x(locator).scrollTo();
        return this;
    }

    public PageElement checkElement() {
        if ($x(locator).exists()) {
            return this;
        } else {
            throw new RuntimeException("Element is not checked!");
        }
    }

    public PageElement notContainsText(String expected) {
        $x(locator).shouldNotHave(Condition.text(expected));
        return this;
    }

    public PageElement shouldNot(Condition... condition) {
        $x(locator).shouldNot(condition);
        return this;
    }
}