package tests;

import Pages.FormSubmittedPage;
import Pages.WebFormPage;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WebFormTest {

    WebDriver driver;

//    public void runTest(WebDriver driver) {
//
//        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
//
//        // Fill text input
//        WebElement textInput = driver.findElement(By.name("my-text"));
//        textInput.sendKeys("Selenium Test");
//
//        // Submit form
//        WebElement submitButton = driver.findElement(By.cssSelector("button"));
//        submitButton.click();
//
//        // Validate result
//        WebElement message = driver.findElement(By.id("message"));
//        assertEquals("Received!", message.getText());
//    }

//    @Test
//    public void testChrome() {
//
//        driver = new ChromeDriver();
//        runTest(driver);
//    }
    @Test
    void testFormSubmission(){
        driver = new FirefoxDriver();
        WebFormPage webFormPage = new WebFormPage(driver);
        webFormPage.openPage();
        webFormPage.fillText("Selenium Test");
        webFormPage.clickButton();

        FormSubmittedPage formSubmittedPage = new FormSubmittedPage(driver);
        assertEquals("Received!", formSubmittedPage.getMessage());
    }

//    @Test
//    public void testFirefox() {
//
//        driver = new FirefoxDriver();
//        runTest(driver);
//    }

    @AfterEach
    public void teardown() {

        if (driver != null) {
            driver.quit();
        }
    }
}