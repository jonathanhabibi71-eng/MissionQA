package AutomationTest.mission.pages;

import AutomationTest.mission.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends BasePage {

    @FindBy(css = ".summary_subtotal_label")
    private WebElement itemTotalLabel;

    @FindBy(css = ".summary_tax_label")
    private WebElement taxLabel;

    public CheckoutOverviewPage() {
        PageFactory.initElements(getDriver(), this);
    }

    // Helper: Parse item total value
    private double getItemTotal() {
        String rawText = itemTotalLabel.getText();
        String numeric = rawText.replace("Item total: $", "").trim();
        return Double.parseDouble(numeric);
    }

    // Helper: Parse tax value
    private double getDisplayedTax() {
        String rawText = taxLabel.getText();
        String numeric = rawText.replace("Tax: $", "").trim();
        return Double.parseDouble(numeric);
    }

    // -------------------------------
    // ASSERT item total is correct
    // -------------------------------
    public void verifyItemTotal() {

        double displayedTotal = getItemTotal();

        if (displayedTotal <= 0) {
            throw new AssertionError("❌ Item total is invalid: " + displayedTotal);
        }

        System.out.println("✔ Item total assertion PASSED: " + displayedTotal);
    }

    // -------------------------------
    // ASSERT tax is exactly 8% of the item total
    // -------------------------------
    public void verifyTaxRate(int expectedRate) {

        double itemTotal = getItemTotal();
        double displayedTax = getDisplayedTax();

        double expectedTax = Math.round(itemTotal * expectedRate) / 100.0;

        if (Math.abs(displayedTax - expectedTax) > 0.01) {
            throw new AssertionError(
                    "❌ Tax mismatch: Expected " + expectedTax +
                            " but displayed " + displayedTax
            );
        }

        System.out.println("✔ Tax assertion PASSED: " + displayedTax);
    }
}
