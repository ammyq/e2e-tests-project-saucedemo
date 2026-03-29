package tests;


import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Lesson3Test {

    WebDriver driver;

    public void runTest(WebDriver driver)  {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        String currentURL = driver.getCurrentUrl();
        System.out.println(currentURL + " Success!");

        System.out.println("title: " +driver.getTitle());

        //File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        //String home = System.getProperty("/Users/amyquijano/Documents/screenshots"); // gets /Users/yourname
        //String path = home + "/Users/amyquijano/Documents/screenshots";
        //Files.copy(screenshot.toPath(), Paths.get(path));

        //driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/button")).click(); -we can't use it because if dev adds a new div in the form that will broke it the test
        //driver.findElement(By.cssSelector(".btn")).click(); - we can't use css selector because we can have more buttons in the form

        driver.findElement(By.xpath("//button[contains(.,'Submit')]")).click(); // we can use xpath because we know the button is in the form
    }

    @Test
    public void testFirefox() {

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
