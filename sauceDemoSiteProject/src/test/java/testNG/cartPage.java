package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class cartPage extends commonActions {

    @BeforeClass
    public void login() {
        loginToSauceDemo();
        // Wait until inventory page is loaded
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        WebElement item = driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));
        item.click();
        WebElement cart = driver.findElement(By.className("shopping_cart_link"));
        cart.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.htm"));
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
    public void productsText(){
        assertPageTitle("Your Cart");
    }

    @Test(priority = 5)
    public void productsTextIncorrect(){
        assertPageTitleIncorrect("Ypur Cart");
    }

    @Test(priority = 4)
    public  void cartbuttonCheck(){
        WebElement cartButton = driver.findElement(By.className("shopping_cart_link"));
        cartButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.htm"));
    }

    @Test(priority = 5)
    public void cartBadgeCheck(){
        WebElement cartBadge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        Assert.assertEquals(cartBadge.getText(), "1");
    }

    @Test(priority = 6)
    public void quantityCheck(){
        WebElement quantity = driver.findElement(By.className("cart_quantity_label"));
        boolean quantityVisibility = quantity.isDisplayed();

        Assert.assertEquals(quantity.getText(), "QTY");
    }

    @Test(priority = 6)
    public void quantityIncorrectCheck(){
        WebElement quantity = driver.findElement(By.className("cart_quantity_label"));
        boolean quantityVisibility = quantity.isDisplayed();

        Assert.assertNotEquals(quantity.getText(), "QTYY");
    }

    @Test(priority = 7)
    public void descriptionCheck(){
        WebElement description = driver.findElement(By.className("cart_desc_label"));
        boolean descriptionVisibility = description.isDisplayed();

        Assert.assertEquals(description.getText(), "Description");
    }

    @Test(priority = 7)
    public void descriptionIncorrectCheck(){
        WebElement description = driver.findElement(By.className("cart_desc_label"));
        boolean descriptionVisibility = description.isDisplayed();

        Assert.assertNotEquals(description.getText(), "Descriptionn");
    }

    @Test(priority = 8)
    public void quantityNumberCheck(){
        WebElement quantityNumber = driver.findElement(By.className("cart_quantity"));
        boolean quantityNumberVisibility = quantityNumber.isDisplayed();

        Assert.assertEquals(quantityNumber.getText(), "1");
    }

    @Test(priority = 8)
    public void quantityNumberIncorrectCheck(){
        WebElement quantityNumber = driver.findElement(By.className("cart_quantity"));
        boolean quantityNumberVisibility = quantityNumber.isDisplayed();

        Assert.assertNotEquals(quantityNumber.getText(), "2");
    }

    @Test(priority = 9)
    public void itemNameCheck(){
        WebElement itemName = driver.findElement(By.className("inventory_item_name"));
        boolean itemNameVisible = itemName.isDisplayed();

        String expected = "Sauce Labs Fleece Jacket";
        Assert.assertEquals(itemName.getText(), expected);
    }

    @Test(priority = 9)
    public void itemNameIncorrectCheck(){
        WebElement itemName = driver.findElement(By.className("inventory_item_name"));
        boolean itemNameVisible = itemName.isDisplayed();

        String expected = "Sauce Labs Fleece Jackett";
        Assert.assertNotEquals(itemName.getText(), expected);
    }

    @Test(priority = 9)
    public void itemNameLinkCheck(){
        WebElement itemNameLink = driver.findElement(By.className("inventory_item_name"));
        itemNameLink.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=5"));

        driver.navigate().back();
    }

    @Test(priority = 10)
    public void itemDescriptionCheck(){
        WebElement itemDescription = driver.findElement(By.className("inventory_item_desc"));
        boolean itemDescriptionVisibiity = itemDescription.isDisplayed();

        String expected ="It's not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";
        Assert.assertEquals(itemDescription.getText(), expected);
    }

    @Test(priority = 10)
    public void itemDescriptionIncorrectCheck(){
        WebElement itemDescription = driver.findElement(By.className("inventory_item_desc"));
        boolean itemDescriptionVisibiity = itemDescription.isDisplayed();

        String expected ="It'ss not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";
        Assert.assertNotEquals(itemDescription.getText(), expected);
    }

    @Test(priority = 11)
    public void itemPricecheck(){
        WebElement itemPrice = driver.findElement(By.className("inventory_item_price"));
        boolean itemPriceVisible = itemPrice.isDisplayed();

        Assert.assertEquals(itemPrice.getText(),"$49.99");
    }

    @Test(priority = 11)
    public void itemPriceIncorrectCheck(){
        WebElement itemPrice = driver.findElement(By.className("inventory_item_price"));
        boolean itemPriceVisible = itemPrice.isDisplayed();

        Assert.assertNotEquals(itemPrice.getText(),"$49.98");
    }
//    @Test(priority = 12)
//    public void removeButtonCheck(){
//        WebElement removeButton = driver.findElement(By.id("remove-sauce-labs-fleece-jacket"));
//        boolean removeButtonVisibility = removeButton.isDisplayed();
//        boolean removeButtonEnable = removeButton.isEnabled();
//
//        System.out.println(removeButtonEnable);
//
//        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
//        int initialCount = Integer.parseInt(cartBadge.getText());
//
//        System.out.println(initialCount);
//
//        removeButton.click();
//
//        boolean invisible = wait.until(
//                ExpectedConditions.invisibilityOfElementLocated(By.id("shopping_cart_badge"))
//        );
//        Assert.assertTrue(invisible, "Element should be invisible");
//    }

    @Test(priority = 12)
    public void continueButtonCheck() {
        WebElement continueButton = driver.findElement(By.id("continue-shopping"));
        boolean continueButtonVisibility = continueButton.isDisplayed();
        boolean continueButtonEnable = continueButton.isEnabled();

        continueButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory.html"));

        driver.navigate().back();
    }

    @Test(priority = 13)
    public void checkoutButtonCheck(){
        WebElement chechoutButton = driver.findElement(By.id("checkout"));
        boolean checkoutButtonVisibility = chechoutButton.isDisplayed();
        boolean checkoutButtonEnable = chechoutButton.isEnabled();

        chechoutButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));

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
    /// ///socialmedia
}
