package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class commonActions extends base {
    // CORE LOGIN FLOWS
    public void loginToSauceDemo() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    public void verifyBurgerMenu() {
        driver.findElement(By.id("react-burger-menu-btn")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-cross-btn")));
        driver.findElement(By.id("react-burger-cross-btn")).click();
    }

    public void assertHeader() {
        Assert.assertEquals(driver.findElement(By.className("app_logo")).getText(), "Swag Labs");
    }

    public void assertHeaderIncorrect() {
        Assert.assertNotEquals(driver.findElement(By.className("app_logo")).getText(), "Swag Labss");
    }

    public void assertPageTitle(String expected) {
        Assert.assertEquals(driver.findElement(By.className("title")).getText(), expected);
    }

    public  void assertPageTitleIncorrect(String expected) {
        Assert.assertNotEquals(driver.findElement(By.className("title")).getText(), expected);
    }

    public void goToCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
        driver.navigate().back();
    }

    public void verifyFooter() {
        Assert.assertEquals(driver.findElement(By.className("footer_copy")).getText(),
                "© 2025 Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy");
    }

    public void verifyAllItems(){
        driver.findElement(By.id("react-burger-menu-btn")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("inventory_sidebar_link"))).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        driver.navigate().back();
    }

    public void verifyAbout(){
        driver.findElement(By.id("react-burger-menu-btn")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("about_sidebar_link"))).click();
        wait.until(ExpectedConditions.urlContains("saucelabs.com"));
        driver.navigate().back();
    }

    public void verifyLogut(){
        driver.findElement(By.id("react-burger-menu-btn")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link"))).click();
        wait.until(ExpectedConditions.urlContains("www.saucedemo.com"));
        driver.navigate().back();
    }
}
