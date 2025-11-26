package AutomationTest.mission.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    // shared driver
    protected static WebDriver driver;

    // default timeout
    protected static final long DEFAULT_TIMEOUT_SECONDS = 10;

    // constructor
    public BasePage() {
    }

    // ------------ DRIVER HANDLING -----------------

    public static void setDriver(WebDriver webDriver) {
        driver = webDriver;
    }

    public static WebDriver getDriver() {
        return driver;
    }

    // ------------ WAIT METHODS -----------------

    // method with custom timeout

    protected WebDriverWait createWait(long timeoutInSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    // default wait
    protected WebDriverWait createWait() {
        return createWait(DEFAULT_TIMEOUT_SECONDS);
    }

    // ------------ COMMON ACTIONS -----------------
    protected void openUrl(String url) {
        driver.get(url);
    }

    protected void click(WebElement element) {
        createWait().until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text) {
        WebElement el = createWait().until(ExpectedConditions.visibilityOf(element));
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return createWait().until(ExpectedConditions.visibilityOf(element)).getText();
    }
}
