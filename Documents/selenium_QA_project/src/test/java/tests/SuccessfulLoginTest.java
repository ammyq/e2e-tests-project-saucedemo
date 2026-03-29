package tests;


import Pages.LoginFormPage;
import Pages.ProductsFormPage;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.Assert;
import Pages.Screenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SuccessfulLoginTest {
    WebDriver driver;

    @Test
    void AddingItem(){
        driver = new FirefoxDriver();
        LoginFormPage loginFormPage = new LoginFormPage(driver);
        loginFormPage.openWeb();
        loginFormPage.fillUser1();
        loginFormPage.fillPass();
        loginFormPage.clickButton2();

        ProductsFormPage productsFormPage = new ProductsFormPage(driver);
        String title = productsFormPage.getTitleForm();
        Assert.assertEquals(title, "Products");

    }

    @AfterMethod
    void teardown(ITestResult result) {

        if (driver != null) {
            Screenshot.TakeScreenshot(driver, result.getName());
            driver.quit();
        }
    }

}
