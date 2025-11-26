package AutomationTest.mission;

import AutomationTest.mission.base.BasePage;
import AutomationTest.mission.base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hook {

    private WebDriver driver;

    // 🔥 ONLY launch browser for UI scenarios
    @Before("@UI")
    public void setUpUI() {
        DriverFactory.initDriver();       // create driver
        driver = DriverFactory.getDriver(); // get driver
        BasePage.setDriver(driver);         // pass to BasePage
    }

    // 🔥 Do NOT run for API scenarios
    @After("@UI")
    public void tearDownUI(Scenario scenario) {
        driver = DriverFactory.getDriver();

        if (driver != null) {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
            driver.quit();
        }
    }
}
