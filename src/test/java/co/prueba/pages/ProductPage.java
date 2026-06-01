package co.prueba.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage extends PageObject {

    @FindBy(xpath = "//a[contains(text(),'Add to cart')]")
    private WebElementFacade addToCartButton;

    public void addToCart() {
        waitFor(Duration.ofSeconds(2));
        addToCartButton.click();

        // Aceptar alerta de confirmación
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        waitFor(Duration.ofSeconds(1));
    }

    public void goBack() {
        getDriver().navigate().back();
        waitFor(Duration.ofSeconds(2));
    }
}
