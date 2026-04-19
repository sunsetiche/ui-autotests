package tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import extensions.CustomExtension;
import org.example.config.ConfigurationProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.codeborne.selenide.Selenide.refresh;
import static org.example.type.PageElement.getElement;

@ExtendWith(CustomExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SomeUiTest {

    @Test
    public void checkMethods() {

        String standUrl = ConfigurationProcessor.getRequiredProperty("stand_url");

        Selenide.open(standUrl);
        refresh();

        getElement("Рынки").shouldNotBeVisible();
        getElement("О ГУГЛЕ").shouldNotExist();
        getElement("О ГУГЛЕ").shouldNot(Condition.exist);
        getElement("О компании").click();
        getElement("О ГУГЛЕ").shouldBeAvailable();
        getElement("О ГУГЛЕ").click();
        getElement("Красный баннер Google").shouldCssValueMatch(
                "background-color", "rgba(255, 5, 8, 1)"
        );
        getElement("Красный баннер Google").shouldCssValueMatch(
                "font-size", "17px"
        );
        getElement("Красный баннер Google").shouldNotCssValueMatch(
                "font-size", "18px"
        );
        getElement("Красный баннер Google").shouldAttributeMatch(
                "red-header", "class"
        );
        getElement("Пользователям").scrollTo();
        getElement("Пользователям").checkElement();
        getElement("Пользователям").notContainsText("test");
        getElement("Пользователям").click();
    }
}
