package AutomationTest.mission.StepDefinition;

import AutomationTest.mission.pages.CheckoutInformationPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CheckoutSteps {

    private final CheckoutInformationPage checkoutPage = new CheckoutInformationPage();

    @Given("I type <{string}> for First Name")
    public void i_type_for_first_name(String firstName) {
        checkoutPage.enterFirstName(firstName);
    }

    @Given("I type <{string}> for Last Name")
    public void i_type_for_last_name(String lastName) {
        checkoutPage.enterLastName(lastName);
    }


    @Given("I type <{string}> for ZIP\\/Postal Code")
    public void i_type_for_zip_postal_code(String zip) {
        checkoutPage.enterPostalCode(zip);
    }


    @When("I click on the CONTINUE button")
    public void i_click_on_the_continue_button() {
        checkoutPage.clickContinue();
    }



}
