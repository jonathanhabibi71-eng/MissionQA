package AutomationTest.mission.pages;

import AutomationTest.mission.base.BasePage;
import AutomationTest.mission.utils.LoadProp;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    private final LoadProp loadProp = new LoadProp();

    // --------- LOCATORS (SauceDemo login) ---------
    @FindBy(id = "user-name")
    private WebElement userNameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    // --------- CONSTRUCTOR ---------
    public HomePage() {
        // Use the static driver from BasePage
        PageFactory.initElements(getDriver(), this);
    }

    // --------- ACTIONS ---------
    public void openHomePage() {
        String url = loadProp.getProperty("baseUrl");
        if (url == null || url.isEmpty()) {
            throw new RuntimeException("Property 'baseUrl' is missing or empty in the properties file");
        }
        openUrl(url);   // BasePage.openUrl() -> driver.get(url)
    }

    public void login(String userName, String password)  {
        type(userNameInput, userName);
        type(passwordInput, password);
        click(loginButton);

    }

}
