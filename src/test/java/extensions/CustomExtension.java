package extensions;

import com.codeborne.selenide.Selenide;
import org.example.config.ConfigurationProcessor;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class CustomExtension implements BeforeAllCallback, AfterAllCallback, ExtensionContext.Store.CloseableResource {

    @Override
    public void beforeAll(ExtensionContext extensionContext) {
        ConfigurationProcessor.setProperty("uiConfigFile", "ui_env.properties");
        System.setProperty("webdriver.chrome.driver", "C:\\driver\\chromedriver.exe");
    }

    @Override
    public void afterAll(ExtensionContext extensionContext) {
        Selenide.closeWindow();
        Selenide.closeWebDriver();
    }

    @Override
    public void close() throws Throwable {
    }
}
