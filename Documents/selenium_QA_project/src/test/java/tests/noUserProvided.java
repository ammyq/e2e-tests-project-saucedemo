package tests;

import Pages.LoginFormPage;
import Pages.Screenshot;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class noUserProvided {
    WebDriver driver;

    @Test
    void NoUserFilled(){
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

    @AfterMethod
    void teardown(ITestResult result) {

        if (driver != null) {
            Screenshot.TakeScreenshot(driver, result.getName());
            driver.quit();
        }
    }
}


