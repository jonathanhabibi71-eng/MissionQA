package AutomationTest.mission.StepDefinition;

import AutomationTest.mission.pages.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.datatable.DataTable;

import java.util.List;

public class ProductSteps {

    private final ProductsPage productsPage = new ProductsPage();

    @Given("I add the following items to the basket")
    public void i_add_the_following_items_to_the_basket(DataTable dataTable) {
        // Single column, so we can read it as a List<String>
        List<String> items = dataTable.asList();
        productsPage.addItemsToCart(items);
    }

    @Given("I click on the shopping cart")
    public void iClickOnCart() {
        productsPage.clickOnCart();
    }

    @Given("I should see {int} items added to the shopping cart")
    public void i_should_see_items_added_to_the_shopping_cart(Integer expectedCount) {
        int actualCount = productsPage.getCartBadgeCount();
        if (actualCount != expectedCount) {
            throw new AssertionError("Expected " + expectedCount + " but found " + actualCount);
        }
    }
}
