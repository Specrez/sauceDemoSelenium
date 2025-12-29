package testNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class login extends base {

    // Define elements as instance variables
    WebElement username;
    WebElement password;
    WebElement button;

    @BeforeMethod
    public void setUpElements() {
        // Initialize elements before each test
        username = driver.findElement(By.id("user-name"));
        password = driver.findElement(By.id("password"));
        button = driver.findElement(By.id("login-button"));
    }

    @Test(priority = 1)
    public void invalidUsername() throws InterruptedException{
        username.clear();
        username.sendKeys("oshadha");
        password.clear();
        password.sendKeys("secret_sauce");
        button.click();

        Thread.sleep(1000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorBanner = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']"))
        );

        System.out.println(errorBanner.getText());
        Assert.assertTrue(errorBanner.isDisplayed());
    }

    @Test(priority = 2)
    public void validUsernameInvalidPassword() throws InterruptedException{
        username.clear();
        username.sendKeys("standard_user");
        password.clear();
        password.sendKeys("wrong_password");
        button.click();

        Thread.sleep(1000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorBanner = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']"))
        );

        System.out.println(errorBanner.getText());
        Assert.assertTrue(errorBanner.isDisplayed());
    }

    @Test(priority = 3)
    public void invalidUsernameInvalidPassword() throws InterruptedException{
        username.clear();
        username.sendKeys("oshadha");
        password.clear();
        password.sendKeys("wrong_password");
        button.click();
        Thread.sleep(1000);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorBanner = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']"))
        );

        System.out.println(errorBanner.getText());
        Assert.assertTrue(errorBanner.isDisplayed());
    }

    @Test(priority = 4)
    public void validDetails() throws InterruptedException{
        username.clear();
        username.sendKeys("standard_user");
        password.clear();
        password.sendKeys("secret_sauce");
        button.click();

        Thread.sleep(1000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Wait until URL contains "inventory.html"
        boolean urlContains = wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertTrue(urlContains, "Login failed: URL does not contain 'inventory.html'");
    }

}
