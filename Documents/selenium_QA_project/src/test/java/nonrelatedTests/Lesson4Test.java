package nonrelatedTests;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Lesson4Test {
    WebDriver driver;

    public void runTest(WebDriver driver) throws IOException, InterruptedException {

        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        driver.findElement(By.name("my-textarea")).sendKeys("Hello World");
        driver.findElement(By.name("my-textarea")).sendKeys("Amit was here!!");

        String myInputVar = driver.findElement(By.name("my-textarea")).getAttribute("value");
        assertEquals("Hello WorldAmit was here!!", myInputVar);

        String mySelect = driver.findElement(By.name("my-select")).getText();
        System.out.println("myDataList= "+ mySelect);


        WebElement myDropdownElement = driver.findElement(By.name("my-select"));
        Select mySelectDropdown = new Select(myDropdownElement);
        mySelectDropdown.selectByVisibleText("Three");


        mySelectDropdown.selectByValue("2");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (WebElement checkbox : checkboxes) {
            if (checkbox.isSelected()) {
                checkbox.click();
            }
        }

        assertFalse(driver.findElement(By.name("my-disabled")).isEnabled());
        assertTrue(driver.findElement(By.name("my-disabled")).isDisplayed());
        Thread.sleep(3000);

        List<WebElement> myList = driver.findElements(By.tagName("input"));
        System.out.println(myList.size());

        driver.get("https://www.selenium.dev/selenium/web/mouseOver.html");

        Actions actions = new Actions(driver);
        WebElement myBox = driver.findElement(By.id("redbox"));
        actions.moveToElement(myBox);
        actions.perform();

        Thread.sleep(3000);

        driver.navigate().back();


    }

    @Test
    public void testFirefox() throws IOException, InterruptedException {

        driver = new FirefoxDriver();
        runTest(driver);
    }

    @AfterEach
    public void teardown() {

        if (driver != null) {
            driver.quit();
        }
    }
}