package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class SampleAppPage extends Form {

    private static final By USERNAME_FIELD = By.name("UserName");
    private static final By PASSWORD_FIELD = By.name("Password");
    private static final By LOGIN_BUTTON = By.id("login");
    private static final By MESSAGE_TEXT = By.id("loginstatus");

    private final ITextBox usernameTextBox = getElementFactory().getTextBox(USERNAME_FIELD, "Username Field");
    private final ITextBox passwordTextBox = getElementFactory().getTextBox(PASSWORD_FIELD, "Password Field");
    private final IButton loginButton = getElementFactory().getButton(LOGIN_BUTTON, "Login Button");
    private final ILabel messageText = getElementFactory().getLabel(MESSAGE_TEXT, "Message Success");

    public SampleAppPage() {

        super(By.id("login"), "Form Authentication Page");
    }

    public void login(String username, String password) {
        usernameTextBox.clearAndType(username);
        passwordTextBox.clearAndTypeSecret(password);
        loginButton.click();
    }

    public String messageSuccess() {
        return messageText.getText();
    }
}
