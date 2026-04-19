package page;

import org.example.annotation.FindLocatorBy;
import org.example.type.PageElement;

public class LoginPage {

    @FindLocatorBy(value = "Логин")
    public static PageElement login = new PageElement("//input[@type='username']");

    @FindLocatorBy(value = "Пароль")
    public static PageElement password = new PageElement("//input[@type='password']");

    @FindLocatorBy(value = "Форма авторизации. Кнопка логин")
    public static PageElement loginButton = new PageElement("//button[@type='submit']");

    @FindLocatorBy(value = "Форма авторизации")
    public static PageElement authForm = new PageElement("//div[@class='main login']");
}
