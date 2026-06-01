package co.prueba.steps;

import co.prueba.pages.CartPage;
import co.prueba.pages.CheckoutPage;
import co.prueba.pages.HomePage;
import co.prueba.pages.ProductPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import net.thucydides.core.annotations.Steps;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CompraSteps {

    @Steps
    private HomePage homePage;

    @Steps
    private ProductPage productPage;

    @Steps
    private CartPage cartPage;

    @Steps
    private CheckoutPage checkoutPage;

    @Given("el usuario se encuentra en la página principal de DemoBlaze")
    public void elUsuarioSeEncuentraEnLaPaginaPrincipal() {
        homePage.navigateTo();
    }

    @When("el usuario agrega el producto {string} al carrito")
    public void elUsuarioAgregaElProductoAlCarrito(String productName) {
        homePage.clickOnProduct(productName);
        productPage.addToCart();
        productPage.goBack();
    }

    @When("el usuario navega al carrito de compras")
    public void elUsuarioNavegaAlCarrito() {
        homePage.navigateToCart();
    }

    @Then("el carrito debe contener {int} productos")
    public void elCarritoDebeContener(int cantidad) {
        int itemsEnCarrito = cartPage.getCartItemCount();
        assertThat(itemsEnCarrito)
            .as("El carrito debería contener %d productos pero contiene %d", cantidad, itemsEnCarrito)
            .isEqualTo(cantidad);
    }

    @When("el usuario completa el formulario de compra con los datos:")
    public void elUsuarioCompletaElFormulario(DataTable dataTable) {
        Map<String, String> datos = dataTable.asMap(String.class, String.class);
        cartPage.clickPlaceOrder();
        checkoutPage.fillForm(
            datos.get("nombre"),
            datos.get("pais"),
            datos.get("ciudad"),
            datos.get("tarjeta"),
            datos.get("mes"),
            datos.get("anio")
        );
    }

    @When("el usuario confirma la compra")
    public void elUsuarioConfirmaLaCompra() {
        checkoutPage.clickPurchase();
    }

    @Then("la compra debe completarse exitosamente")
    public void laCompraDebeCompletarseExitosamente() {
        assertThat(checkoutPage.isPurchaseSuccessful())
            .as("La compra debería haberse completado con un mensaje de confirmación")
            .isTrue();
        checkoutPage.clickOk();
    }
}
