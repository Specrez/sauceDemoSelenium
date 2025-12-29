package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class addToCart extends base {
    @BeforeClass
    public void login() {
        // Chrome options can be set in base driver initialization if needed
        // Locate login elements
        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        // Enter credentials and login
        username.clear();
        username.sendKeys("standard_user");
        password.clear();
        password.sendKeys("secret_sauce");
        loginButton.click();

        // Wait until inventory page is loaded
        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    @Test(priority = 1)
    public void addToCartNoItem(){

        boolean badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.className("shopping_cart_badge")));

        System.out.println(badge);

    }

    @Test(priority = 2)
    public void addToCartWithOneItem(){
        WebElement addingAItem = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addingAItem.click();

        WebElement badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));

        String expected = "1";
        String text = badge.getText();

        if (expected.equals(text)){
            System.out.println("Cart is equal to 1");
        }
        else {
            System.out.println("cart is not 1");
        }
    }

    @Test(priority = 3)
    public void removeButton() throws InterruptedException{
        Thread.sleep(1000);
        WebElement removeButton = driver.findElement(By.id("remove-sauce-labs-backpack"));
        removeButton.click();
    }

    @Test(priority = 4)
    public void addToCartWithTwoItems(){
        WebElement addingAItem = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addingAItem.click();
        WebElement addingAItem2 = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
        addingAItem2.click();

        WebElement badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));

        String expected = "2";
        String text = badge.getText();

        if (expected.equals(text)){
            System.out.println("Cart is equal to 2");
        }
        else {
            System.out.println("cart is not 2");
        }
    }

    @Test(priority = 5)
    public void addToCartButton(){
        WebElement button = driver.findElement(By.className("shopping_cart_link"));
        button.click();

    }

    @Test(priority = 6)
    public void removeButtonAddToCart() throws InterruptedException{
        Thread.sleep(1000);
        WebElement removebutton = driver.findElement(By.id("remove-sauce-labs-backpack"));
        removebutton.click();
    }

    @Test(priority = 7)
    public void itemNameLink(){
        WebElement clickItemName = driver.findElement(By.className("inventory_item_name"));
        clickItemName.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=0"));
    }

    @Test(priority = 8)
    public void removeButtonOnLink(){
        WebElement removeButton = driver.findElement(By.id("remove"));
        removeButton.click();
    }

    @Test(priority = 9)
    public void addToCartButtonOnLink(){
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart"));
        addToCartButton.click();
    }

    @Test(priority = 10)
    public void CartBadgeOnLink(){

        WebElement badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));

        String expected = "1";
        String text = badge.getText();

        if (expected.equals(text)){
            System.out.println("Cart is equal to 1");
        }
        else {
            System.out.println("cart is not 1");
        }
    }

    @Test(priority = 11)
    public void cartButtonOnLink(){
        WebElement button = driver.findElement(By.className("shopping_cart_link"));
        button.click();
    }

    @Test(priority = 12)
    public void continueShoppingButton(){
        WebElement continueShoppingButton = driver.findElement(By.id("continue-shopping"));
        continueShoppingButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory.html"));
    }

    @Test(priority = 13)
    public void checkAddToCartButtonAgain(){
        WebElement addingAItem = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addingAItem.click();
    }

    @Test(priority = 14)
    public void checkBadgeIncreaseAgain(){
        WebElement badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));

        String expected = "2";
        String text = badge.getText();

        if (expected.equals(text)){
            System.out.println("Cart is equal to 2");
        }
        else {
            System.out.println("cart is not 2");
        }
    }

    @Test(priority = 15)
    public void addToCartButtonAgain(){
        WebElement button = driver.findElement(By.className("shopping_cart_link"));
        button.click();
    }

    @Test(priority = 16)
    public void checkoutButton(){
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));
    }

    @Test(priority = 17)
    public void addToCartButtonOnCheckout(){
        WebElement button = driver.findElement(By.className("shopping_cart_link"));
        button.click();
    }
    @Test(priority = 18)
    public void checkoutButtonAgain(){
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));
    }


    @Test(priority = 33)
    public void continueButtonWorks(){
        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));

        firstName.sendKeys("Oshadha");
        lastName.sendKeys("Weerakoon");
        zipCode.sendKeys("1234");

        driver.findElement(By.id("continue")).click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-two.html"));
    }

    @Test(priority = 34)
    public void cartButtonInStepTwo(){
        WebElement button = driver.findElement(By.className("shopping_cart_link"));
        button.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.html"));
    }

    @Test(priority = 35)
    public void itemLinkOnStepTwo(){
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));

        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));

        firstName.sendKeys("Oshadha");
        lastName.sendKeys("Weerakoon");
        zipCode.sendKeys("1234");

        driver.findElement(By.id("continue")).click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-two.html"));

        WebElement clickItemName = driver.findElement(By.className("inventory_item_name"));
        clickItemName.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=0"));

        driver.navigate().back();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-two.html"));
    }

    @Test(priority = 36)
    public void cancelButtonOnStepTwo(){
        WebElement cancelButton = driver.findElement(By.id("cancel"));
        cancelButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory.html"));
    }

    @Test(priority = 37)
    public void finishButton(){
        WebElement button = driver.findElement(By.className("shopping_cart_link"));
        button.click();
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));

        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));

        firstName.sendKeys("Oshadha");
        lastName.sendKeys("Weerakoon");
        zipCode.sendKeys("1234");

        driver.findElement(By.id("continue")).click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-two.html"));

        WebElement clickItemName = driver.findElement(By.className("inventory_item_name"));
        clickItemName.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=0"));

        driver.navigate().back();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-two.html"));

        WebElement finishButton = driver.findElement(By.id("finish"));
        finishButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-complete.html"));
    }

    @Test(priority = 38)
    public void backHomeButton(){
        WebElement backHomeButton = driver.findElement(By.id("back-to-products"));
        backHomeButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory.html"));
    }

    @Test(priority = 39)
    public void cartBadgeZero(){

        boolean badge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.className("shopping_cart_badge")));
        System.out.println(badge);
    }


}
