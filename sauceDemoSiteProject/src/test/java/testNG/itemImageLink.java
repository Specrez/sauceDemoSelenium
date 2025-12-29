package testNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class itemImageLink extends commonActions {

    @BeforeClass
    public void login() {
        loginToSauceDemo();

        // Wait until inventory page is loaded
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        WebElement imageLink = driver.findElement(By.id("item_5_img_link"));
        imageLink.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=5"));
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
    public void headerincorrect(){
        assertHeaderIncorrect();
    }

    @Test(priority = 4)
    public void backToProducts() {
        WebElement back = driver.findElement(By.id("back-to-products"));
        back.click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        driver.navigate().back();
    }

    @Test(priority = 5)
    public void itemNameIncorrect(){
        WebElement itemName = driver.findElement(By.cssSelector(".inventory_details_name.large_size"));
        boolean itemNamevisibility = itemName.isDisplayed();

        Assert.assertNotEquals(itemName.getText(), "Saucee Labs Fleece Jacket");
    }

    @Test(priority = 6)
    public void itemNameCheck(){
        WebElement itemName = driver.findElement(By.cssSelector(".inventory_details_name.large_size"));
        boolean itemNameVisible = itemName.isDisplayed();

        String expected = "Sauce Labs Fleece Jacket";
        Assert.assertEquals(itemName.getText(), expected);
    }

    @Test(priority = 7)
    public void itemDescriptionIncorrect(){
        WebElement itemdesc = driver.findElement(By.cssSelector(".inventory_details_desc.large_size"));

        boolean itemDescriptionVisibility = itemdesc.isDisplayed();

        String expected = "It'ss not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";

        Assert.assertNotEquals(itemdesc.getText(), expected);
    }

    @Test(priority = 8)
    public void itemDescriptionCheck(){
        WebElement itemdesc = driver.findElement(By.cssSelector(".inventory_details_desc.large_size"));
        boolean itemdescvisibility = itemdesc.isDisplayed();

        String expected = "It's not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";
        Assert.assertEquals(itemdesc.getText(),expected );
    }

    @Test(priority = 9)
    public void itemPriceIncorrectCheck(){
        WebElement itemPrice = driver.findElement(By.className("inventory_details_price"));

        boolean itemPriceVisibility = itemPrice.isDisplayed();

        Assert.assertNotEquals(itemPrice.getText(), "$29.98");
    }

    @Test(priority = 10)
    public void itemPriceCheck(){
        WebElement itemPrice = driver.findElement(By.className("inventory_details_price"));
        boolean itemPriceVisibility = itemPrice.isDisplayed();

        String expected = "$49.99";

        Assert.assertEquals(itemPrice.getText(), expected);
    }

    @Test(priority = 11)
    public void addToCartButtonCheck(){
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart"));
        boolean addToCartButtonVisibility = addToCartButton.isDisplayed();
        addToCartButton.click();

        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        int count = Integer.parseInt(cartBadge.getText());
        Assert.assertEquals(count, 1, "Cart count should be 1 after adding the item!");

        WebElement removeButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("remove")));
    }

    @Test(priority = 12)
    public void removeFromCart() {
        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        int initialCount = Integer.parseInt(cartBadge.getText());
        System.out.println(initialCount);

        driver.findElement(By.id("remove")).click();

        boolean cartBadgeNot = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("shopping_cart_badge")));

    }

    // ------------------- FOOTER TEST -------------------
    @Test(priority = 20)
    public void footerCopyright() {
        verifyFooter();
    }

    // ------------------- MENU NAVIGATION -------------------
    @Test(priority = 21)
    public void allItems() {
        verifyAllItems();
    }

    @Test(priority = 22)
    public void about() {
        verifyAbout();
    }

    @Test(priority = 25)
    public void logout() {
        verifyLogut();
    }

    //social links
}
