package testNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class checkoutStepOne extends commonActions {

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
        assertPageTitle("Checkout: Your Information");
    }

    @Test(priority = 5)
    public void productsTextIncorrect(){
        assertPageTitleIncorrect("Checkout: Your Informationt");
    }

    @Test(priority = 6)
    public  void cartButtonCheck(){
        WebElement cartButton = driver.findElement(By.className("shopping_cart_link"));
        boolean cartButtonDisplay = cartButton.isDisplayed();
        boolean cartButonEnabled = cartButton.isEnabled();
        cartButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.htm"));
        driver.navigate().back();
    }

    @Test(priority = 7)
    public void caartBadgeCheck(){
        WebElement cartBadge = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        Assert.assertEquals(cartBadge.getText(), "1");
    }

    @Test(priority = 8)
    public void cancelButton(){
        WebElement cancelButton = driver.findElement(By.id("cancel"));
        cancelButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.html"));
    }

    @Test(priority = 9)
    public void checkoutButtonAfterCancel(){
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));
    }

    private String submitForm(String fName, String lName, String zip) {
        driver.get("https://www.saucedemo.com/checkout-step-one.html");
        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));

        firstName.clear();
        lastName.clear();
        zipCode.clear();

        if (fName != null) firstName.sendKeys(fName);
        if (lName != null) lastName.sendKeys(lName);
        if (zip   != null) zipCode.sendKeys(zip);

        driver.findElement(By.id("continue")).click();

        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']"))
        );
        return error.getText().trim();
    }

    @Test(priority = 10)
    public void firstNameDisplay(){
        WebElement firstName = driver.findElement(By.id("first-name"));
        boolean firstNameVisibility = firstName.isDisplayed();
        boolean firstNameEnable = firstName.isEnabled();
        System.out.println(firstNameVisibility + " First Name displayed");
    }

    @Test(priority = 11)
    public void lastNameDisplay(){
        WebElement lastName = driver.findElement(By.id("last-name"));
        boolean lastNameVisibility = lastName.isDisplayed();
        boolean lastNameEnable = lastName.isEnabled();
        System.out.println(lastNameVisibility + " Last Name displayed");
    }

    @Test(priority = 12)
    public void ZipCodeDisplay(){
        WebElement zipcode = driver.findElement(By.id("postal-code"));
        boolean zipCodeVisibility = zipcode.isDisplayed();
        boolean zipCodeEnable = zipcode.isEnabled();
        System.out.println(zipCodeVisibility + " Zip displayed");
    }

    @Test(priority = 13)
    public void sendKeysFirstName(){
        WebElement firstName = driver.findElement(By.id("first-name"));
        firstName.sendKeys("Oshadha");
    }

    @Test(priority = 14)
    public void sendKeysLastName(){
        WebElement lastName = driver.findElement(By.id("last-name"));
        lastName.sendKeys("Weerakoon");
    }

    @Test(priority = 15)
    public void ZipCodeSendKeys(){
        WebElement zipCode = driver.findElement(By.id("postal-code"));
        zipCode.sendKeys("1234");
    }

    @Test(priority = 16)
    public void onlyFirstNameAndContinue() {
        Assert.assertEquals(submitForm("Oshadha", null, null),
                "Error: Last Name is required");
    }

    @Test(priority = 17)
    public void onlyLastNameAndContinue() {
        Assert.assertEquals(submitForm(null, "Weerakoon", null),
                "Error: First Name is required");
    }

    @Test(priority = 18)
    public void onlyZipcodeAndContinue() {
        Assert.assertEquals(submitForm(null, null, "1234"),
                "Error: First Name is required");
    }

    @Test(priority = 19)
    public void firstNameLastNameAndContinue() {
        Assert.assertEquals(submitForm("Oshadha", "Weerakoon", null),
                "Error: Postal Code is required");
    }

    @Test(priority = 20)
    public void firstNameZipCodeAndContinue() {
        Assert.assertEquals(submitForm("Oshadha", null, "1234"),
                "Error: Last Name is required");
    }

    @Test(priority = 21)
    public void lastNameZipCodeAndContinue() {
        Assert.assertEquals(submitForm(null, "Weerakoon", "1234"),
                "Error: First Name is required");
    }

    // ------------------- FOOTER TEST -------------------
    @Test(priority = 22)
    public void footerCopyright() {
        verifyFooter();
    }

    // ------------------- MENU NAVIGATION -------------------
    @Test(priority = 23)
    public void allItems() {
        verifyAllItems();
    }

    @Test(priority = 24)
    public void about() {
        verifyAbout();
    }

//    @Test(priority = 25)
//    public void logout() {
//        verifyLogut();
//    }

    @Test(priority = 26)
    public void cancelButtonWithFilled(){
        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));

        firstName.sendKeys("Oshadha");
        lastName.sendKeys("Weerakoon");
        zipCode.sendKeys("1234");

        WebElement cancelButton = driver.findElement(By.id("cancel"));
        cancelButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/cart.html"));
    }

    @Test(priority = 27)
    public void checkoutButtonAfterCancelWithFilled(){
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-step-one.html"));

        WebElement firstName = driver.findElement(By.id("first-name"));
        WebElement lastName  = driver.findElement(By.id("last-name"));
        WebElement zipCode   = driver.findElement(By.id("postal-code"));

        Assert.assertEquals(firstName.getText(), "");
        Assert.assertEquals(lastName.getText(), "");
        Assert.assertEquals(zipCode.getText(), "");
    }

    @Test(priority = 28)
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


    //socialmedia


}
