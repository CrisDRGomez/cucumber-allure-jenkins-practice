package hooks;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;

import io.cucumber.java.After;
import io.cucumber.java.Before;

import utils.EnvDataReader;



import static io.qameta.allure.Allure.step;

public class Hooks {

    @Before
    public void setup() {
        step("Open the browser and navigate to the main page", () -> {
            Browser browser = AqualityServices.getBrowser();
            browser.maximize();
            browser.goTo(EnvDataReader.getEnvData().getHost());
        });
    }

    @After
    public void teardown() {
        step("Close the browser", () -> {
            if (AqualityServices.isBrowserStarted()) {
                AqualityServices.getBrowser().quit();
            }
        });
    }
}
