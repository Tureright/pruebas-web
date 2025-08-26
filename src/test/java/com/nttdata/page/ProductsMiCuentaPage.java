package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductsMiCuentaPage {
    public static By userName = By.xpath("//*[@id=\"_desktop_user_info\"]/div/a[2]");

    public static By categoriesMenu = By.id("top-menu");
    public static By clothesCategory = By.id("category-3");
    public static By menSubCategory = By.xpath("//*[@id='subcategories']/ul/li[1]");

    public static By firstProduct = By.xpath("//*[@id=\"js-product-list\"]/div[1]/div/article/div/div[2]/h2");

    public static By addQuantity = By.xpath("//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[1]/div/span[3]/button[1]");
    public static By addToCartButton = By.xpath( "//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[2]/button");

    public static By productAddedMessage = By.xpath( "//*[@id=\"myModalLabel\"]");
    public static By totalPrice = By.xpath( "//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/p[4]/span[2]");
    public static By unitPrice = By.xpath( "//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[1]/div/div[2]/p");

    public static By totalProducts = By.xpath( "//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[1]/div/div[2]/span[3]");

    public static By finalizarCompraButton = By.xpath( "//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/div/a");

    public static By tituloCarrito = By.xpath("//*[@id=\"main\"]/div/div[1]/div/div[1]/h1");
}
