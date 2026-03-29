package tests;

import Pages.LoginFormPage;
import Pages.ProductsFormPage;
import Pages.CartFormPage;
import Pages.Screenshot;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import static org.testng.Assert.assertEquals;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class AddVerifyRemoveItem {
    WebDriver driver;

    @Test
    void AddVerifyRemoveItemTest(){
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);

        LoginFormPage loginFormPage = new LoginFormPage(driver);
        loginFormPage.openWeb();
        loginFormPage.fillUser1();
        loginFormPage.fillPass();
        loginFormPage.clickButton2();

        ProductsFormPage productsFormPage = new ProductsFormPage(driver);
        String title = productsFormPage.getTitleForm();
        assertEquals(title, "Products");

        productsFormPage.ProductClick();
        productsFormPage.CartClickButton();

        CartFormPage cartFormPage = new CartFormPage(driver);
        cartFormPage.RemoveItem();
    }

    @AfterMethod
    void teardown(ITestResult result) {

        if (driver != null) {
            Screenshot.TakeScreenshot(driver, result.getName());
            driver.quit();
        }
    }
}