package testNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class inventory extends commonActions {

    @BeforeClass
    public void login() {
        loginToSauceDemo();
        // Wait until inventory page is loaded
        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

    // ------------------- MENU TESTS -------------------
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
        assertPageTitle("Products");
    }

    @Test(priority = 5)
    public void productsTextIncorrect(){
        assertPageTitleIncorrect("Productss");
    }

    @Test(priority = 6)
    public void cartButton() {
        goToCart();
    }

    // ------------------- SORT TESTS -------------------
    @Test(priority = 7)
    public void verifySortAToZ() {
        Select sort = new Select(driver.findElement(By.className("product_sort_container")));
        sort.selectByValue("az");

        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));
        List<String> names = items.stream().map(WebElement::getText).collect(Collectors.toList());
        List<String> sorted = new ArrayList<>(names);
        Collections.sort(sorted);

       Assert.assertEquals(names, sorted, "Sorting A to Z failed");
    }

    @Test(priority = 8)
    public void verifySortZToA() {
        Select sort = new Select(driver.findElement(By.className("product_sort_container")));
        sort.selectByValue("za");

        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));
        List<String> names = items.stream().map(WebElement::getText).collect(Collectors.toList());
        List<String> sorted = new ArrayList<>(names);
        Collections.sort(sorted, Collections.reverseOrder());

        Assert.assertEquals(names, sorted, "Sorting Z to A failed");
    }

    @Test(priority = 9)
    public void verifyPriceLowToHigh() {
        Select sort = new Select(driver.findElement(By.className("product_sort_container")));
        sort.selectByValue("lohi");

        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
        List<Double> priceValues = prices.stream()
                .map(p -> Double.parseDouble(p.getText().replace("$", "")))
                .collect(Collectors.toList());
        List<Double> sorted = new ArrayList<>(priceValues);
        Collections.sort(sorted);

        Assert.assertEquals(priceValues, sorted, "Price sorting Low to High failed");
    }

    @Test(priority = 10)
    public void verifyPriceHighToLow() {
        Select sort = new Select(driver.findElement(By.className("product_sort_container")));
        sort.selectByValue("hilo");

        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));
        List<Double> priceValues = prices.stream()
                .map(p -> Double.parseDouble(p.getText().replace("$", "")))
                .collect(Collectors.toList());

        List<Double> sorted = new ArrayList<>(priceValues);
        sorted.sort(Collections.reverseOrder());

        Assert.assertEquals(priceValues, sorted, "Price sorting High to Low failed");
    }

    // ------------------- ITEM NAVIGATION TESTS -------------------

    @Test(priority = 11)
    public void itemNameIncorrect(){
        WebElement itemName = driver.findElement(By.id("item_5_title_link"));
        boolean itemNamevisibility = itemName.isDisplayed();

        Assert.assertNotEquals(itemName.getText(), "Saucee Labs Fleece Jacket");
    }

    @Test(priority = 12)
    public void itemName(){
        WebElement itemName = driver.findElement(By.id("item_5_title_link"));
        boolean itemNamevisibility = itemName.isDisplayed();

        Assert.assertEquals(itemName.getText(), "Sauce Labs Fleece Jacket");
        itemName.click();

        wait.until(ExpectedConditions.urlContains("inventory-item.html?id=5"));
        driver.navigate().back();
    }

    @Test(priority = 13)
    public void itemImage(){
        WebElement itemImage = driver.findElement(By.id("item_5_img_link"));
        boolean itemImageVisibility = itemImage.isDisplayed();

        itemImage.click();

        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/inventory-item.html?id=5"));
        driver.navigate().back();
    }

    @Test(priority = 14)
    public void itemDescriptionIncorrect(){
        WebElement desc = driver.findElement(By.xpath(
                "//a[@id='item_4_title_link']/following-sibling::div[contains(@class,'inventory_item_desc')]"
        ));

        boolean itemDescriptionVisibility = desc.isDisplayed();

        String expected = "It'ss not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office.";

        Assert.assertNotEquals(desc.getText(), expected);
    }

    @Test(priority = 15)
    public void itemDescription(){
        WebElement desc = driver.findElement(By.xpath(
                "//a[@id='item_4_title_link']/following-sibling::div[contains(@class,'inventory_item_desc')]"
        ));

        boolean itemDescriptionVisibility = desc.isDisplayed();

        String expected = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";

        Assert.assertEquals(desc.getText(), expected);
    }

    @Test(priority = 16)
    public void itemPriceIncorrectCheck(){
        WebElement itemPrice = driver.findElement(By.xpath(
                "//a[@id='item_4_title_link']" +
                        "/ancestor::div[contains(@class,'inventory_item')]" +
                        "//div[contains(@class,'inventory_item_price')]"
        ));
        boolean itemPriceVisibility = itemPrice.isDisplayed();

        Assert.assertNotEquals(itemPrice.getText(), "$29.98");
    }

    @Test(priority = 17)
    public void itemPriceCheck(){
        WebElement itemPrice = driver.findElement(By.xpath(
                "//a[@id='item_4_title_link']" +
                        "/ancestor::div[contains(@class,'inventory_item')]" +
                        "//div[contains(@class,'inventory_item_price')]"
        ));
        boolean itemPriceVisibility = itemPrice.isDisplayed();

        Assert.assertEquals(itemPrice.getText(), "$29.99");
    }

    // ------------------- CART TESTS -------------------
    @Test(priority = 18)
    public void verifyAddToCartButton() {
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addToCartButton.click();

        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        int count = Integer.parseInt(cartBadge.getText());
        Assert.assertEquals(count, 1, "Cart count should be 1 after adding the first item!");
    }

    @Test(priority = 19)
    public void removeFromCart() {
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        int initialCount = Integer.parseInt(cartBadge.getText());

        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        int updatedCount = Integer.parseInt(cartBadge.getText());

        Assert.assertEquals(updatedCount, initialCount - 1, "Cart count did not decrease correctly!");
    }

    // ------------------- SOCIAL MEDIA LOGO TESTS -------------------
    private void verifySocialMediaLink(String className, String expectedURL) {
        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.className(className)).click();

        wait.until(driver -> driver.getWindowHandles().size() > 1);

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        Assert.assertTrue(driver.getCurrentUrl().contains(expectedURL));
        driver.close();
        driver.switchTo().window(originalWindow);
    }

//    @Test(priority = 11)
//    public void socialMediaLogos() {
//        verifySocialMediaLink("social_facebook", "https://www.facebook.com/saucelabs");
//        verifySocialMediaLink("social_twitter", "https://www.twitter.com/saucelabs");
//        verifySocialMediaLink("social_linkedin", "https://www.linkedin.com/company/sauce-labs/");
//    }

    // ------------------- FOOTER TEST -------------------
    @Test(priority = 20)
    public void footerCopyright() {
        verifyFooter();
    }

    // ------------------- MENU NAVIGATION -------------------
    @Test(priority = 21)
    public void allItems() {
        verifyAllItems();
        driver.findElement(By.id("react-burger-cross-btn")).click();
    }

    @Test(priority = 22)
    public void about() {
        verifyAbout();
    }

    @Test(priority = 23)
    public void logout() {
        verifyLogut();
    }
}
