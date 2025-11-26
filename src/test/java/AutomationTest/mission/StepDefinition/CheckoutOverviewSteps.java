package AutomationTest.mission.StepDefinition;

import AutomationTest.mission.pages.CheckoutOverviewPage;
import io.cucumber.java.en.Then;

public class CheckoutOverviewSteps {

    private final CheckoutOverviewPage overviewPage = new CheckoutOverviewPage();

    @Then("Item total will be equal to the total of items on the list")
    public void item_total_will_be_equal_to_the_total_of_items_on_the_list() {
        overviewPage.verifyItemTotal();
    }

    @Then("a Tax rate of {int} % is applied to the total")
    public void a_tax_rate_is_applied_to_the_total(Integer taxRate) {
        overviewPage.verifyTaxRate(taxRate);
    }
}

