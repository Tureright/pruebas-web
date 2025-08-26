package com.nttdata.stepsdefinitions;

import com.nttdata.steps.ProductsLoginSteps;
import com.nttdata.steps.ProductsStoreSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class ProductStepDefinitions {
    private WebDriver driver;


    @Given("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store");
        screenShot();
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        ProductsLoginSteps productsLoginSteps = new ProductsLoginSteps(driver);

        productsLoginSteps.navegarAlLogin();
        productsLoginSteps.ingresarUsuario(usuario);
        productsLoginSteps.ingresarClave(clave);
        boolean isLogged = productsLoginSteps.iniciarSesion();


        Assert.assertTrue("Se ha iniciado sesión correctamente", isLogged);
        screenShot();


    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);
        productsStoreSteps.irACategoria(categoria);
        productsStoreSteps.irASubCategoria(subcategoria);
        screenShot();

    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);
        productsStoreSteps.seleccionarPrimerProducto();
        productsStoreSteps.ingresarCantidad(cantidad);
        productsStoreSteps.agregarAlCarrito();
        screenShot();
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);

        boolean productIsAdded = productsStoreSteps.validarProductoAgregado();

        Assert.assertTrue("El producto fue agregado al carrito", productIsAdded);
        screenShot();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);
        boolean priceIsCorrect = productsStoreSteps.validarCalculoPrecio();
        Assert.assertTrue("El cálculo del precio es correcto", priceIsCorrect);
        screenShot();
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);
        productsStoreSteps.finalizarCompra();
        screenShot();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);
        String tituloCarrito = productsStoreSteps.validarTituloCarrito();
        System.out.println(tituloCarrito);
        Assert.assertEquals(
                "El titlo de la pagina de carrito debe ser SHOPPING CART",
                "SHOPPING CART",
                tituloCarrito);
        screenShot();

    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        ProductsStoreSteps productsStoreSteps = new ProductsStoreSteps(driver);
        boolean priceIsCorrect = productsStoreSteps.validarCalculoPrecioCarrito();
        Assert.assertTrue("El cálculo del precio es correcto", priceIsCorrect);
        screenShot();
    }
}
