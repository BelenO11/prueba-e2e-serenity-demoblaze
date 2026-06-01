package co.prueba.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

import java.time.Duration;

public class CheckoutPage extends PageObject {

    @FindBy(id = "name")
    private WebElementFacade nameField;

    @FindBy(id = "country")
    private WebElementFacade countryField;

    @FindBy(id = "city")
    private WebElementFacade cityField;

    @FindBy(id = "card")
    private WebElementFacade cardField;

    @FindBy(id = "month")
    private WebElementFacade monthField;

    @FindBy(id = "year")
    private WebElementFacade yearField;

    @FindBy(xpath = "//button[contains(text(),'Purchase')]")
    private WebElementFacade purchaseButton;

    @FindBy(xpath = "//div[contains(@class,'sweet-alert')]//h2")
    private WebElementFacade confirmationTitle;

    @FindBy(xpath = "//div[contains(@class,'sweet-alert')]//button[contains(text(),'OK')]")
    private WebElementFacade okButton;

    public void fillForm(String name, String country, String city,
                         String card, String month, String year) {
        nameField.type(name);
        countryField.type(country);
        cityField.type(city);
        cardField.type(card);
        monthField.type(month);
        yearField.type(year);
    }

    public void clickPurchase() {
        purchaseButton.click();
        waitFor(Duration.ofSeconds(3));
    }

    public boolean isPurchaseSuccessful() {
        return confirmationTitle.isVisible() &&
               confirmationTitle.getText().contains("Thank you");
    }

    public void clickOk() {
        okButton.click();
    }
}
