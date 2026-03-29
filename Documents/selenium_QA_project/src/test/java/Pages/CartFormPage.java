package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartFormPage {
    WebDriver webDriver;
    By RemoveButton = By.id("remove-sauce-labs-bike-light");
    By ContinueShoppButton = By.id("login-button");
    By CheckoutButton = By.id("checkout");
    By TitleCart = By.className("title");
    By CartButton = By.className("shopping-cart-link");

    public CartFormPage (WebDriver webDriver){

        this.webDriver = webDriver;
    }

    public void openWeb() {

        webDriver.get("https://www.saucedemo.com/");
    }
    public void RemoveItem() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        webDriver.findElement(RemoveButton).click();
    }
}