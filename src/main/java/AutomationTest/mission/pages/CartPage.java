package AutomationTest.mission.pages;

import AutomationTest.mission.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends BasePage {

    // All items listed in the cart
    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    // Checkout button
    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage() {
        PageFactory.initElements(getDriver(), this);
    }

    // ✔ Verify each item has the expected quantity (1)
    public void verifyAllItemsQuantity(int expectedQty) {
        for (WebElement item : cartItems) {

            String qtyText = item.findElement(By.cssSelector(".cart_quantity"))
                    .getText()
                    .trim();

            int qty = Integer.parseInt(qtyText);

            if (qty != expectedQty) {
                String name = item.findElement(By.cssSelector(".inventory_item_name"))
                        .getText()
                        .trim();

                throw new AssertionError(
                        "Expected qty " + expectedQty +
                                " but found " + qty +
                                " for item: " + name
                );
            }
        }
    }

    // ✔ Remove an item by name
    public void removeItemByName(String itemName) {

        for (WebElement item : cartItems) {

            String name = item.findElement(By.cssSelector(".inventory_item_name"))
                    .getText()
                    .trim();

            if (name.equalsIgnoreCase(itemName.trim())) {

                WebElement removeButton =
                        item.findElement(By.cssSelector("button.cart_button"));

                removeButton.click();
                break;
            }
        }
    }

    // ✔ Click Checkout button
    public void clickCheckout() {
        checkoutButton.click();
    }
}
