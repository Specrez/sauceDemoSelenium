package testNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class checkoutOverview extends commonActions {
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
        assertPageTitle("Checkout: Overview");
    }

    @Test(priority = 5)
    public void productsTextIncorrect(){
        assertPageTitleIncorrect("Checkout: Overviewt");
    }

    @Test(priority = 6)
    public  void caartbuttonCheck(){
        WebElement cartButton = driver.findElement(By.className("shopping_cart_link"));
        cartButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.htm"));

        driver.navigate().back();
    }

    @Test(priority = 7)
    public void cartBadgeCheck(){
        WebElement cartBadge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        Assert.assertEquals(cartBadge.getText(), "1");
    }

    @Test(priority = 8)
    public void quantityCheck(){
        WebElement quantity = driver.findElement(By.className("cart_quantity_label"));
        boolean quantityVisibility = quantity.isDisplayed();

        Assert.assertEquals(quantity.getText(), "QTY");
    }

    @Test(priority = 9)
    public void descriptionIncorrectCheck(){
        WebElement description = driver.findElement(By.className("cart_desc_label"));
        boolean descriptionVisibility = description.isDisplayed();

        Assert.assertNotEquals(description.getText(), "Descriptionn");
    }

    @Test(priority = 10)
    public void descriptionCheck(){
        WebElement description = driver.findElement(By.className("cart_desc_label"));
        boolean descriptionVisibility = description.isDisplayed();

        Assert.assertEquals(description.getText(), "Description");
    }

    @Test(priority = 11)
    public void quantityNumberIncorrectCheck(){
        WebElement quantityNumber = driver.findElement(By.className("cart_quantity"));
        boolean quantityNumberVisibility = quantityNumber.isDisplayed();

        Assert.assertNotEquals(quantityNumber.getText(), "2");
    }

    @Test(priority = 12)
    public void quantityNumberCheck(){
        WebElement quantityNumber = driver.findElement(By.className("cart_quantity"));
        boolean quantityNumberVisibility = quantityNumber.isDisplayed();

        Assert.assertEquals(quantityNumber.getText(), "1");
    }

    @Test(priority = 13)
    public void itemNameCheck(){
        WebElement itemName = driver.findElement(By.className("inventory_item_name"));
        boolean itemNameVisible = itemName.isDisplayed();

        String expected = "Sauce Labs Fleece Jacket";
        Assert.assertEquals(itemName.getText(), expected);
    }

    @Test(priority = 14)
    public void itemNameIncorrectCheck(){
        WebElement itemName = driver.findElement(By.className("inventory_item_name"));
        boolean itemNameVisible = itemName.isDisplayed();

        String expected = "Saucee Labs Fleece Jacket";
        Assert.assertNotEquals(itemName.getText(), expected);
    }

    @Test(priority = 15)
    public void itemNameLinkCheck(){
        WebElement itemNameLink = driver.findElement(By.className("inventory_item_name"));
        itemNameLink.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=5"));

        driver.navigate().back();
    }

    @Test(priority = 16)
    public void itemDescriptionCheck(){
        WebElement itemDescription = driver.findElement(By.className("inventory_item_desc"));
        boolean itemDescriptionVisibiity = itemDescription.isDisplayed();

        String expected ="It's not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";
        Assert.assertEquals(itemDescription.getText(), expected);
    }

    @Test(priority = 17)
    public void itemDescriptionIncorrectCheck(){
        WebElement itemDescription = driver.findElement(By.className("inventory_item_desc"));
        boolean itemDescriptionVisibiity = itemDescription.isDisplayed();

        String expected ="It'ss not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";
        Assert.assertNotEquals(itemDescription.getText(), expected);
    }

    @Test(priority = 18)
    public void itemPricecheck(){
        WebElement itemPrice = driver.findElement(By.className("inventory_item_price"));
        boolean itemPriceVisible = itemPrice.isDisplayed();

        Assert.assertEquals(itemPrice.getText(),"$49.99");
    }

    @Test(priority = 19)
    public void itemPriceIncorrectcheck(){
        WebElement itemPrice = driver.findElement(By.className("inventory_item_price"));
        boolean itemPriceVisible = itemPrice.isDisplayed();

        Assert.assertNotEquals(itemPrice.getText(),"$49.89");
    }

    @Test(priority = 20)
    public void paymentInfoIncorrectCheck(){
        WebElement paymentInfo  = driver.findElement(By.cssSelector("div[data-test='payment-info-label']"));
        boolean paymentInfoVisible = paymentInfo.isDisplayed();

        Assert.assertNotEquals(paymentInfo.getText(), "Paymentt Information:");
    }

    @Test(priority = 21)
    public void paymentInfoCheck(){
        WebElement paymentInfo  = driver.findElement(By.cssSelector("div[data-test='payment-info-label']"));
        boolean paymentInfoVisible = paymentInfo.isDisplayed();

        Assert.assertEquals(paymentInfo.getText(), "Payment Information:");
    }

    @Test(priority = 22)
    public void paymentNumberCheck(){
        WebElement paymentNumber = driver.findElement(By.cssSelector("div[data-test='payment-info-value']"));
        boolean paymentNumberVisible = paymentNumber.isDisplayed();

        Assert.assertEquals(paymentNumber.getText(), "SauceCard #31337");
    }

    @Test(priority = 23)
    public void paymentNumberIncorrectCheck(){
        WebElement paymentNumber = driver.findElement(By.cssSelector("div[data-test='payment-info-value']"));
        boolean paymentNumberVisible = paymentNumber.isDisplayed();

        Assert.assertNotEquals(paymentNumber.getText(), "SauceCardd #31337");
    }

    @Test(priority = 24)
    public void ShippingInfoCheck(){
        WebElement shippingNumber = driver.findElement(By.cssSelector("div[data-test='shipping-info-label']"));
        boolean shippingVisible = shippingNumber.isDisplayed();

        Assert.assertEquals(shippingNumber.getText(), "Shipping Information:");
    }

    @Test(priority = 25)
    public void ShippingInformationCheck(){
        WebElement shippingDescription = driver.findElement(By.cssSelector("div[data-test='shipping-info-value']"));
        boolean shippingDescriptionVisible = shippingDescription.isDisplayed();

        Assert.assertEquals(shippingDescription.getText(), "Free Pony Express Delivery!");
    }

    @Test(priority = 26)
    public void ShippingInformationIncorrectCheck(){
        WebElement shippingDescription = driver.findElement(By.cssSelector("div[data-test='shipping-info-value']"));
        boolean shippingDescriptionVisible = shippingDescription.isDisplayed();

        Assert.assertNotEquals(shippingDescription.getText(), "Freee Pony Express Delivery!");
    }

    @Test(priority = 27)
    public void TotalPriceCheck(){
        WebElement totalLabel = driver.findElement(By.cssSelector("div[data-test='total-info-label']"));
        boolean totalVisible = totalLabel.isDisplayed();

        Assert.assertEquals(totalLabel.getText(), "Price Total");
    }

    @Test(priority = 28)
    public void TotalPriceIncorrectCheck(){
        WebElement totalLabel = driver.findElement(By.cssSelector("div[data-test='total-info-label']"));
        boolean totalVisible = totalLabel.isDisplayed();

        Assert.assertNotEquals(totalLabel.getText(), "Price Ttotal");
    }

    @Test(priority = 29)
    public void TotalPriceDetailCheck(){
        WebElement totalPriceLabel = driver.findElement(By.cssSelector("div[data-test='subtotal-label']"));
        boolean totalPriceVisible = totalPriceLabel.isDisplayed();

        Assert.assertEquals(totalPriceLabel.getText(), "Item total: $49.99");
    }

    @Test(priority = 30)
    public void TotalPriceDetailIncorrectCheck(){
        WebElement totalPriceLabel = driver.findElement(By.cssSelector("div[data-test='subtotal-label']"));
        boolean totalPriceVisible = totalPriceLabel.isDisplayed();

        Assert.assertNotEquals(totalPriceLabel.getText(), "Itemm total: $49.99");
    }

    @Test(priority = 31)
    public void taxPriceCheck(){
        WebElement taxLabel = driver.findElement(By.cssSelector("div[data-test='tax-label']"));
        boolean taxPriceVisible = taxLabel.isDisplayed();

        Assert.assertEquals(taxLabel.getText(), "Tax: $4.00");
    }

    @Test(priority = 32)
    public void taxPriceIncorrectCheck(){
        WebElement taxLabel = driver.findElement(By.cssSelector("div[data-test='tax-label']"));
        boolean taxPriceVisible = taxLabel.isDisplayed();

        Assert.assertNotEquals(taxLabel.getText(), "Tax: $4.000");
    }

    @Test(priority = 33)
    public void finalTotalCheck(){
        WebElement finalTotalLabel = driver.findElement(By.cssSelector("div[data-test='total-label']"));
        boolean finalTotalVisible = finalTotalLabel.isDisplayed();

        Assert.assertEquals(finalTotalLabel.getText(), "Total: $53.99");
    }

    @Test(priority = 34)
    public void finalTotalIncorrectCheck(){
        WebElement finalTotalLabel = driver.findElement(By.cssSelector("div[data-test='total-label']"));
        boolean finalTotalVisible = finalTotalLabel.isDisplayed();

        Assert.assertNotEquals(finalTotalLabel.getText(), "Total: $53.39");
    }

    // ------------------- FOOTER TEST -------------------
    @Test(priority = 32)
    public void footerCopyright() {
        verifyFooter();
    }

    // ------------------- MENU NAVIGATION -------------------
    @Test(priority = 33)
    public void allItems() {
        verifyAllItems();
    }

    @Test(priority = 34)
    public void about() {
        verifyAbout();
    }

//    @Test(priority = 35)
//    public void logout() {
//        verifyLogut();
//    }

    @Test(priority = 35)
    public void cancelButton(){
        WebElement cancelButton = driver.findElement(By.id("cancel"));
        cancelButton.click();

        driver.navigate().back();
    }

    @Test(priority = 36)
    public void finishButton(){
        WebElement finishButton = driver.findElement(By.id("finish"));
        finishButton.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-complete.html"));
    }


}
