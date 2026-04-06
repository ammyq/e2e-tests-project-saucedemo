package nonrelatedTests;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HappypathBuy {

    WebDriver driver;

    public void runTest(WebDriver driver) throws InterruptedException {

        driver.get("https://www.saucedemo.com/");

        WebElement UserInput = driver.findElement(By.id("user-name"));
        UserInput.sendKeys("standard_user");

        WebElement PassInput = driver.findElement(By.id("password"));
        PassInput.sendKeys("secret_sauce");

        WebElement LoginButton = driver.findElement(By.id("login-button"));
        LoginButton.click();

        WebElement message = driver.findElement(By.xpath("//*[@class='title']"));
        assertEquals("Products", message.getText());

        WebElement BuybackButton = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        BuybackButton.click();

        WebElement CarButton = driver.findElement(By.xpath("//*[@class='shopping_cart_link']"));
        CarButton.click();

        WebElement CheckoutButton = driver.findElement(By.id("checkout"));
        CheckoutButton.click();
        Thread.sleep(3000);

        WebElement NameInput = driver.findElement(By.name("firstName"));
        NameInput.sendKeys("Amata");

        WebElement LastnameInput = driver.findElement(By.id("last-name"));
        LastnameInput.sendKeys("Fernandez");

        WebElement PCodeInput = driver.findElement(By.id("postal-code"));
        PCodeInput.sendKeys("D13FY23");

        WebElement ContinueButton = driver.findElement(By.id("continue"));
        ContinueButton.click();
        Thread.sleep(3000);

        By MensaCheckout = By.xpath("//*[contains(text(),'Checkout: Overview')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(MensaCheckout));

        WebElement FinishButton = driver.findElement(By.id("finish"));
        FinishButton.click();

        By mensaThanks = By.xpath("//*[contains(text(),'Thank you for your order!')]");

        driver.quit();
    }

    @Test
    public void testFirefox() throws InterruptedException {

        driver = new FirefoxDriver();
        runTest(driver);
    }
            /*  public void testChrome() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-cache");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("autofill.profile_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        ChromeDriver driver = new ChromeDriver(options);
        driver.executeCdpCommand("Network.enable", new HashMap<>());
        driver.executeCdpCommand("Network.setCacheDisabled", Map.of("cacheDisabled", true));
        runTest(driver);
    }

    */
    @AfterEach
    public void teardown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
