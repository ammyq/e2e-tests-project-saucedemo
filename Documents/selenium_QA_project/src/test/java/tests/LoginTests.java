package tests;

import Pages.LoginFormPage;
import Pages.ProductsFormPage;
import org.testng.Assert;
import utils.Screenshot;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import static org.testng.Assert.assertEquals;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class LoginTests {
    WebDriver driver;

    @Test
    void NoPasswordFilled(){
        driver = new FirefoxDriver();
        LoginFormPage loginFormPage = new LoginFormPage(driver);
        loginFormPage.openWeb();
        loginFormPage.fillUser1();
        loginFormPage.PassNotfilled();
        loginFormPage.clickButton2();

        assertEquals(
                loginFormPage.NotPassMen(),
                "Epic sadface: Password is required"
        );

    }

    @Test
    void NoUsernameFilled(){
        driver = new FirefoxDriver();
        LoginFormPage loginFormPage = new LoginFormPage(driver);
        loginFormPage.openWeb();
        loginFormPage.UserNotfilled();
        loginFormPage.fillPass();
        loginFormPage.clickButton2();

        assertEquals(
                loginFormPage.NotUserMen(),
                "Epic sadface: Username is required"
        );
    }

    @Test
    void successfulLogin(){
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

    @Test
    void wrongPasswordFilled(){
        driver = new FirefoxDriver();
        LoginFormPage loginFormPage = new LoginFormPage(driver);
        loginFormPage.openWeb();
        loginFormPage.fillUser1();
        loginFormPage.WrongPass();
        loginFormPage.clickButton2();

        assertEquals(
                loginFormPage.WrongPassMen(),
                "Epic sadface: Username and password do not match any user in this service"
        );

    }

    @AfterMethod
    void teardown(ITestResult result) {

        if (driver != null) {
            Screenshot.TakeScreenshot(driver, result.getName());
            driver.quit();
        }
    }
}