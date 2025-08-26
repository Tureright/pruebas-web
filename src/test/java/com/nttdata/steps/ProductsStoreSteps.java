package com.nttdata.steps;

import com.nttdata.page.ProductsCarritoPage;
import com.nttdata.page.ProductsLoginPage;
import com.nttdata.page.ProductsMiCuentaPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class ProductsStoreSteps {
    private WebDriver driver;
    private WebDriverWait wait;
    public ProductsStoreSteps(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(3));
    }

    public void irACategoria(String categoria) {
        WebElement categoriesMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ProductsMiCuentaPage.categoriesMenu)
        );

        List<WebElement> categorias = categoriesMenu.findElements(By.tagName("li"));

        for (WebElement cat : categorias) {
            String textoCategoria = cat.getText().trim();
            if (textoCategoria.equalsIgnoreCase(categoria)) {
                String idCategoria = cat.getAttribute("id");
                cat.click();
                return;
            }
        }

        throw new RuntimeException("Categoría '" + categoria + "' no encontrada en el menú.");
    }


    public void irASubCategoria(String subcategoria) {
        this.driver.findElement(ProductsMiCuentaPage.menSubCategory).click();
    }

    public void seleccionarPrimerProducto() {
        this.driver.findElement(ProductsMiCuentaPage.firstProduct).click();
    }

    public void ingresarCantidad(int cantidad) {
        WebElement subirCantidad = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsMiCuentaPage.addQuantity)
        );
        for (int i = 1; i < cantidad; i++) {
            subirCantidad.click();
        }

    }

    public void agregarAlCarrito() {
        this.driver.findElement(ProductsMiCuentaPage.addToCartButton).click();
    }

    public boolean validarProductoAgregado() {
        WebElement productAddedMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ProductsMiCuentaPage.productAddedMessage)
        );

        wait.until(driver -> !productAddedMessage.getText().trim().isEmpty());

        return productAddedMessage.isDisplayed();
    }


    public boolean validarCalculoPrecio() {
        WebElement totalPrice = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsMiCuentaPage.totalPrice)
        );
        WebElement unitPrice = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsMiCuentaPage.unitPrice)
        );
        WebElement cantidadTotal = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsMiCuentaPage.totalProducts)
        );


        String cantidadText = cantidadTotal.getText().replaceAll("[^0-9]", "").trim();
        double cantidad = cantidadText.isEmpty() ? 0.0 : Double.parseDouble(cantidadText);

        String totalText = totalPrice.getText().replaceAll("[^0-9.]", "").trim();
        double actualTotalPrice = totalText.isEmpty() ? 0.0 : Double.parseDouble(totalText);

        String unitText = unitPrice.getText().replaceAll("[^0-9.]", "").trim();
        double actualUnitPrice = unitText.isEmpty() ? 0.0 : Double.parseDouble(unitText);

        double expectedTotalPrice = cantidad * actualUnitPrice;

        return actualTotalPrice == expectedTotalPrice;
    }

    public void finalizarCompra() {
        WebElement iniciarSesionButton = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsMiCuentaPage.finalizarCompraButton)
        );
        iniciarSesionButton.click();
    }

    public String validarTituloCarrito() {
        WebElement tituloCarrito = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsMiCuentaPage.tituloCarrito)
        );
        return tituloCarrito.getText();
    }

    public boolean validarCalculoPrecioCarrito() {
        WebElement totalPrice = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsCarritoPage.totalPrice)
        );
        WebElement unitPrice = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsCarritoPage.unitPrice)
        );
        WebElement cantidadTotal = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsCarritoPage.totalProducts)
        );

        String cantidadText = cantidadTotal.getAttribute("value");
        double cantidad = cantidadText.isEmpty() ? 0.0 : Double.parseDouble(cantidadText);
        String totalText = totalPrice.getText().replaceAll("[^0-9.]", "").trim();
        double actualTotalPrice = totalText.isEmpty() ? 0.0 : Double.parseDouble(totalText);
        String unitText = unitPrice.getText().replaceAll("[^0-9.]", "").trim();
        double actualUnitPrice = unitText.isEmpty() ? 0.0 : Double.parseDouble(unitText);
        double expectedTotalPrice = cantidad * actualUnitPrice;

        return actualTotalPrice == expectedTotalPrice;
    }
}
