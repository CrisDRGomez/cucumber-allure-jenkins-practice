package stepdefinitions;

import constants.MainPageNavigation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.MainPage;
import pages.SampleAppPage;

public class LoginSteps {

    MainPage mainPage = new MainPage();
    SampleAppPage sampleAppPage = new SampleAppPage();

    @Given("the main page is open")
    public void openMainPage() {
        Assert.assertTrue(mainPage.state().waitForDisplayed(),
                "Main page is not displayed");
    }

    @When("the use clicks on {string} link")
    public void clickNavLink(String linkName) {
        mainPage.clickNavigationLink(MainPageNavigation.valueOf(
                linkName.toUpperCase().replace(" ", "_")
        ));
    }

    @Then("the Sample App page is shown")
    public void sampleAppCheck() {
        Assert.assertTrue(sampleAppPage.state().waitForDisplayed());
    }

    @When("the user login with random username and a password")
    public void loginWithValidCredentials() {
        String username = "cris";
        String password = "pwd";

        sampleAppPage.login(username, password);
    }

    @Then("The Welcome message is displayed with the information")
    public void messageSuccess() {
        String message = sampleAppPage.messageSuccess();
        Assert.assertEquals(message, "Welcome, cris!", "The messages are not the same");
    }
}
