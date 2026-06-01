package co.prueba.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class CartPage extends PageObject {

    @FindBy(id = "tbodyid")
    private WebElementFacade cartBody;

    @FindBy(xpath = "//button[contains(text(),'Place Order')]")
    private WebElementFacade placeOrderButton;

    public int getCartItemCount() {
        waitFor(Duration.ofSeconds(3));
        List<WebElement> rows = getDriver().findElements(By.cssSelector("#tbodyid tr"));
        return rows.size();
    }

    public void clickPlaceOrder() {
        placeOrderButton.click();
        waitFor(Duration.ofSeconds(2));
    }
}
