package AutomationTest.mission.StepDefinition;

import AutomationTest.mission.pages.HomePage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

import java.util.List;
import java.util.Map;

public class HomePageSteps {

    private final HomePage homePage = new HomePage();

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        homePage.openHomePage();
    }

    @Given("I login in with <userName> and <Password> the following details")
    public void i_login_in_with_user_name_and_password_the_following_details(DataTable dataTable)  {

        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        String userName = rows.get(0).get("userName");
        String password = rows.get(0).get("Password");
        homePage.login(userName, password);

    }

}

