package QA_Bootcamp.Axsos;

import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    
    // Locators
    private static final String LOGIN_LINK = "//a[text()='Log in']";
    private static final String USERNAME_INPUT = "//input[@id='loginusername']";
    private static final String PASSWORD_INPUT = "//input[@id='loginpassword']";
    private static final String LOGIN_BUTTON = "//button[text()='Log in']";
    private static final String LOGOUT_LINK = "//a[text()='Log out']";
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    public void clickLoginLink() {
        click(LOGIN_LINK);
        waitFor(1000);
    }
    
    public void enterUsername(String username) {
        type(USERNAME_INPUT, username);
    }
    
    public void enterPassword(String password) {
        type(PASSWORD_INPUT, password);
    }
    
    public void clickLoginButton() {
        click(LOGIN_BUTTON);
        waitFor(3000);
    }
    
    public void login(String username, String password) {
        clickLoginLink();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    public void logout() {
        click(LOGOUT_LINK);
        waitFor(2000);
    }
}
