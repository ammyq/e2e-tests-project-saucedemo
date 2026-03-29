package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebFormPage {
    WebDriver webDriver;
    By textInput = By.id("my-text-id");
    By passwordInput = By.name("my-password");
    By button = By.cssSelector("button");

    public WebFormPage (WebDriver webDriver)
    {
        this.webDriver = webDriver;

    }
    public void openPage() {

        webDriver.get("https://www.selenium.dev/selenium/web/web-form.html");
    }

    public void fillText(String text){

        webDriver.findElement(textInput).sendKeys(text);
    }
    public void fillPassword(String password){

        webDriver.findElement(passwordInput).sendKeys(password);
    }
    public void clickButton(){

        webDriver.findElement(button).click();
    }


}
