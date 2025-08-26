package com.nttdata.steps;

import com.nttdata.page.ProductsLandingPage;
import com.nttdata.page.ProductsLoginPage;
import com.nttdata.page.ProductsMiCuentaPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsLoginSteps {
    private WebDriver driver;
    private WebDriverWait wait;
    
    public ProductsLoginSteps(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(3));
    }

    public void navegarAlLogin() {
        WebElement iniciarSesionButton = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsLandingPage.iniciarSesionButton)
        );
        iniciarSesionButton.click();

    }

    public void ingresarUsuario(String usuario) {
        WebElement correoInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ProductsLoginPage.correoInput)
        );
        correoInput.clear();
        correoInput.sendKeys(usuario);


    }
    public void ingresarClave(String clave) {
        WebElement claveInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ProductsLoginPage.claveInput)
        );
        claveInput.clear();
        claveInput.sendKeys(clave);
    }
    public boolean iniciarSesion() {
        WebElement iniciarSesionButton = wait.until(
                ExpectedConditions.elementToBeClickable(ProductsLoginPage.iniciarSesionButton)
        );
        iniciarSesionButton.click();

        WebElement miUserName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ProductsMiCuentaPage.userName)
        );
        return miUserName.isDisplayed();

    }
}
