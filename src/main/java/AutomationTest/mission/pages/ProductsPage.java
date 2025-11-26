package AutomationTest.mission.pages;

import AutomationTest.mission.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage extends BasePage {

    // All product cards on the products page
    @FindBy(css = ".inventory_item")
    private List<WebElement> productCards;

    // Cart icon at top-right
    @FindBy(css = "a.shopping_cart_link")
    private WebElement cartIcon;

    // Badge with number of items in cart
    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    public ProductsPage() {
        PageFactory.initElements(getDriver(), this);
    }

    // Click "Add to cart" for a single product by name
    public void addItemToCartByName(String itemName) {
        for (WebElement product : productCards) {
            String name = product
                    .findElement(By.cssSelector(".inventory_item_name"))
                    .getText()
                    .trim();

            if (name.equalsIgnoreCase(itemName.trim())) {
                WebElement addToCartButton =
                        product.findElement(By.cssSelector("button.btn_inventory"));
                addToCartButton.click();
                break;
            }
        }
    }

    // Add multiple items by name
    public void addItemsToCart(List<String> itemNames) {
        for (String name : itemNames) {
            addItemToCartByName(name);
        }
    }

    public void clickOnCart() {
        cartIcon.click();
    }

    // 🔹 Read number shown in the cart badge
    public int getCartBadgeCount() {
        String text = cartBadge.getText().trim();
        return Integer.parseInt(text);
    }
}
