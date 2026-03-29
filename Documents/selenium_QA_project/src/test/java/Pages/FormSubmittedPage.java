package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormSubmittedPage {
    WebDriver webDriver;
    By message = By.id("message");
    public FormSubmittedPage(WebDriver webDriver){
        this.webDriver = webDriver;
    }

    public String getMessage(){
        return webDriver.findElement(message).getText();
    }

}
