package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsFormPage {
    WebDriver webDriver;
    By ProductButton = By.id("add-to-cart-sauce-labs-bike-light");
    By TitleForm = By.className("title");
    By TitleProduct = By.className("inventory_item_name");
    By Filters = By.className("product_sort_container");
    By CartButton = By.className("shopping_cart_link");

    public ProductsFormPage(WebDriver webDriver) {

        this.webDriver = webDriver;
    }
    public void OpenWeb () {

        webDriver.get("https://www.saucedemo.com/");
    }
    public void ProductClick() {

        webDriver.findElement(ProductButton).click();
    }
    public String getTitleForm() {

        return webDriver.findElement(TitleForm).getText();
    }
    public String getTitleProduct() {

        return webDriver.findElement(TitleProduct).getText();
    }
    public void FiltersClick() {

        webDriver.findElement(Filters).click();
    }
    public void CartClickButton() {

        webDriver.findElement(CartButton).click();
    }



}
