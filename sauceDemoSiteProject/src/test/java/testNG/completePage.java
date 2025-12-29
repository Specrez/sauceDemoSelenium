package testNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class completePage extends commonActions {
    @BeforeClass
    public void login() {
        loginToSauceDemo();
        WebElement item = driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));
        item.click();
        WebElement cart = driver.findElement(By.className("shopping_cart_link"));
        cart.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.htm"));
        WebElement chechoutButton = driver.findElement(By.id("checkout"));
        chechoutButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));
        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));
        firstName.sendKeys("Oshadha");
        lastName.sendKeys("Weerakoon");
        zipCode.sendKeys("1234");
        driver.findElement(By.id("continue")).click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-two.html"));
        WebElement finishButton = driver.findElement(By.id("finish"));
        finishButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-complete.html"));
    }

    @Test(priority = 1)
    public void headerThreelines() {
        verifyBurgerMenu();
    }

    @Test(priority = 2)
    public void header(){
        assertHeader();
    }

    @Test(priority = 3)
    public void headerIncorrect(){
        assertHeaderIncorrect();
    }

    @Test(priority = 4)
    public void productsText(){
        assertPageTitle("Checkout: Complete!");
    }

    @Test(priority = 5)
    public void productsTextIncorrect(){assertPageTitleIncorrect("Checkout: Complete");}

    @Test(priority = 6)
    public  void cartbuttonCheck(){
        WebElement cartButton = driver.findElement(By.className("shopping_cart_link"));
        cartButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.htm"));

        driver.navigate().back();
    }

    @Test(priority = 7)
    public void cartBadgeCheck(){
        boolean badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.className("shopping_cart_badge")));
        System.out.println(badge);
    }

    @Test(priority = 8)
    public void thankyouBadgeCheck(){
        WebElement thanyouBadge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("pony_express")));

    }

    @Test(priority = 9)
    public void thankyouTextIncorrectCheck(){
        WebElement thankyouText = driver.findElement(By.className("complete-header"));
        String expected = "Thankk you for your order!";

        Assert.assertNotEquals(thankyouText.getText(), expected);
    }

    @Test(priority = 10)
    public void thankyouTextCheck(){
        WebElement thankyouText = driver.findElement(By.className("complete-header"));
        String expected = "Thank you for your order!";

        Assert.assertEquals(thankyouText.getText(), expected);
    }

    @Test(priority = 11)
    public void thankyouIncorrectContent(){
        WebElement thankyouContent = driver.findElement(By.className("complete-text"));
        String expected = "Yourr order has been dispatched, and will arrive just as fast as the pony can get there!";

        Assert.assertNotEquals(thankyouContent.getText(), expected);
    }

    @Test(priority = 12)
    public void thankyouContent(){
        WebElement thankyouContent = driver.findElement(By.className("complete-text"));
        String expected = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";

        Assert.assertEquals(thankyouContent.getText(), expected);
    }

    // ------------------- FOOTER TEST -------------------
    @Test(priority = 13)
    public void footerCopyright() {
        verifyFooter();
    }

    // ------------------- MENU NAVIGATION -------------------
    @Test(priority = 14)
    public void allItems() {
        verifyAllItems();
    }

    @Test(priority = 15)
    public void about() {
        verifyAbout();
    }

//    @Test(priority = 16)
//    public void logout() {
//        verifyLogut();
//    }

    @Test(priority = 17)
    public void backButtonCheck(){
        WebElement backButton = driver.findElement(By.id("back-to-products"));
        backButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory.html"));
    }
}
