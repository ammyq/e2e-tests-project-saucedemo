package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginFormPage {
    WebDriver webDriver;
    By UserInput = By.id("user-name");
    By PassInput = By.id("password");
    By LoginButton = By.id("login-button");
    By NotUserFilled = By.className("error-message-container");
    By NotPassMessage = By.className("error-message-container");
    By WrongPassMessage = By.className("error-message-container");
    By LogoPage = By.className("app_logo");

    public LoginFormPage (WebDriver webDriver){

        this.webDriver = webDriver;
    }

    public void openWeb() {

        webDriver.get("https://www.saucedemo.com/");
    }

    public void fillUser1(){

        webDriver.findElement(UserInput).sendKeys("standard_user");
    }
    public void fillPass(){

        webDriver.findElement(PassInput).sendKeys("secret_sauce");
    }
    public void UserNotfilled(){

        webDriver.findElement(PassInput).sendKeys("");
    }

    public void PassNotfilled(){

        webDriver.findElement(PassInput).sendKeys("");
    }

    public void WrongUser(){

        webDriver.findElement(PassInput).sendKeys("Hello");
    }

    public void WrongPass(){

        webDriver.findElement(PassInput).sendKeys("Kitty");
    }

    public String NotUserMen(){

        return webDriver.findElement(NotUserFilled).getText();
    }

    public String NotPassMen(){

        return webDriver.findElement(NotPassMessage).getText();
    }
    public String WrongPassMen(){

        return webDriver.findElement(WrongPassMessage).getText();
    }
    public void clickButton2(){

        webDriver.findElement(LoginButton).click();
    }

}
