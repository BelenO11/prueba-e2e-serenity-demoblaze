package co.prueba.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class HomePage extends PageObject {

    private static final String URL = "https://www.demoblaze.com/";

    @FindBy(id = "navi-cart")
    private WebElementFacade cartIcon;

    @FindBy(id = "cartur")
    private WebElementFacade cartLink;

    public void navigateTo() {
        getDriver().get(URL);
        waitFor(Duration.ofSeconds(3));
    }

    public void clickOnProduct(String productName) {
        waitFor(Duration.ofSeconds(2));
        List<WebElement> products = getDriver().findElements(By.className("hrefch"));
        for (WebElement product : products) {
            if (product.getText().trim().equalsIgnoreCase(productName)) {
                product.click();
                return;
            }
        }
        // Si no encontró en la primera página, buscar en categorías
        throw new RuntimeException("Producto no encontrado: " + productName);
    }

    public void navigateToCart() {
        waitFor(Duration.ofSeconds(1));
        cartLink.click();
        waitFor(Duration.ofSeconds(2));
    }
}
