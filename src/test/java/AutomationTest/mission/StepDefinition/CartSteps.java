package AutomationTest.mission.StepDefinition;

import AutomationTest.mission.pages.CartPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

import java.util.List;

public class CartSteps {

    private final CartPage cartPage = new CartPage();

    @Given("I verify that the QTY count for each item should be {int}")
    public void i_verify_that_the_qty_count_for_each_item_should_be(Integer expectedQty) {
        cartPage.verifyAllItemsQuantity(expectedQty);
    }

    @Given("I remove the following <item>:")
    public void i_remove_the_following_item(DataTable dataTable) {
        List<String> items = dataTable.asList();
        String itemName = items.get(1);   // index 0 is header "item", index 1 is the value
        cartPage.removeItemByName(itemName);
    }

    @Given("I click on the CHECKOUT button")
    public void i_click_on_the_checkout_button() {
        cartPage.clickCheckout();
    }
}
