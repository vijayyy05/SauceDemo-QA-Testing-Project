
package com.vijay.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LoginTest {

    // COMMON BROWSER SETUP
    // Opens Brave browser for each test.

    public WebDriver openBrowser() {

        System.setProperty("webdriver.chrome.driver",
                "C:\\selenium\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();

        options.setBinary(
                "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
        );

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        return driver;
    }

    // TEST 1: Valid Login
    // Purpose: Verify login with correct credentials.
    // Expected Result: User should successfully login.

    @Test(priority = 1)
    public void validLoginTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(2000);

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            Assert.assertEquals(driver.getTitle(), "Swag Labs");

            System.out.println("VALID LOGIN TEST PASSED!");

        } finally {
            driver.quit();
        }
    }

    // TEST 2: Invalid Login
    // Purpose: Verify login with incorrect credentials.
    // Expected Result: Error message should appear.

    @Test(priority = 2)
    public void invalidLoginTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("user-name"))
                    .sendKeys("wrong_user");
            Thread.sleep(2000);

            driver.findElement(By.id("password"))
                    .sendKeys("wrong_password");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            String actualError = driver.findElement(
                    By.cssSelector("[data-test='error']")
            ).getText();

            Assert.assertTrue(
                    actualError.contains(
                            "Username and password do not match"
                    )
            );

            System.out.println("INVALID LOGIN TEST PASSED!");

        } finally {
            driver.quit();
        }
    }

    // TEST 3: Empty Login
    // Purpose: Verify login without entering credentials.
    // Expected Result: Username required error should appear.

    @Test(priority = 3)
    public void emptyLoginTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            String actualError = driver.findElement(
                    By.cssSelector("[data-test='error']")
            ).getText();

            Assert.assertTrue(
                    actualError.contains("Username is required")
            );

            System.out.println("EMPTY LOGIN TEST PASSED!");

        } finally {
            driver.quit();
        }
    }

    // TEST 4: Locked Out User Login
    // Purpose: Verify that a locked-out user cannot login.
    // Expected Result: Locked-out error message should appear.

    @Test(priority = 4)
    public void lockedOutUserLoginTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("user-name"))
                    .sendKeys("locked_out_user");
            Thread.sleep(2000);

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            String actualError = driver.findElement(
                    By.cssSelector("[data-test='error']")
            ).getText();

            Assert.assertTrue(
                    actualError.contains(
                            "Sorry, this user has been locked out"
                    )
            );

            System.out.println("LOCKED OUT USER TEST PASSED!");

        } finally {
            driver.quit();
        }
    }

    // TEST 5: Products Page Display
    // Purpose: Verify that products page opens after successful login.
    // Expected Result: Products heading and product list should be visible.

    @Test(priority = 5)
    public void productsPageDisplayTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(2000);

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            boolean headingVisible = driver.findElement(
                    By.className("title")
            ).isDisplayed();

            boolean productListVisible = driver.findElement(
                    By.className("inventory_list")
            ).isDisplayed();

            Assert.assertTrue(headingVisible,
                    "Products heading is not visible!");

            Assert.assertTrue(productListVisible,
                    "Product list is not visible!");

            System.out.println("PRODUCTS PAGE DISPLAY TEST PASSED!");

        } finally {
            driver.quit();
        }
    }

    // TEST 6: Product Sorting - Price Low to High
    // Purpose: Verify products are sorted from cheapest to most expensive.
    // Expected Result: Prices should appear in ascending order.

    @Test(priority = 6)
    public void productSortingLowToHighTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(2000);

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            Select sortDropdown = new Select(
                    driver.findElement(
                            By.className("product_sort_container")
                    )
            );

            // Select Price Low to High
            sortDropdown.selectByValue("lohi");
            Thread.sleep(2000);

            // Read actual prices from website
            List<Double> actualPrices = new ArrayList<>();

            List<WebElement> priceElements = driver.findElements(
                    By.className("inventory_item_price")
            );

            for (WebElement priceElement : priceElements) {

                String priceText = priceElement.getText()
                        .replace("$", "");

                double price = Double.parseDouble(priceText);

                actualPrices.add(price);
            }

            // Create expected ascending order
            List<Double> expectedPrices = new ArrayList<>(actualPrices);

            Collections.sort(expectedPrices);

            // Compare actual and expected order
            Assert.assertEquals(
                    actualPrices,
                    expectedPrices,
                    "Products are NOT sorted Low to High!"
            );

            System.out.println("PRODUCT SORTING LOW TO HIGH TEST PASSED!");
            System.out.println("Actual Prices: " + actualPrices);

        } finally {
            driver.quit();
        }
    }

    // TEST 7: Product Sorting - Price High to Low
    // Purpose: Verify products are sorted from most expensive to cheapest.
    // Expected Result: Prices should appear in descending order.

    @Test(priority = 7)
    public void productSortingHighToLowTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(2000);

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            Select sortDropdown = new Select(
                    driver.findElement(
                            By.className("product_sort_container")
                    )
            );

            // Select Price High to Low
            sortDropdown.selectByValue("hilo");
            Thread.sleep(2000);

            // Read actual product prices
            List<Double> actualPrices = new ArrayList<>();

            List<WebElement> priceElements = driver.findElements(
                    By.className("inventory_item_price")
            );

            for (WebElement priceElement : priceElements) {

                String priceText = priceElement.getText()
                        .replace("$", "");

                double price = Double.parseDouble(priceText);

                actualPrices.add(price);
            }

            // Create expected descending order
            List<Double> expectedPrices = new ArrayList<>(actualPrices);

            expectedPrices.sort(Collections.reverseOrder());

            // Compare actual and expected order
            Assert.assertEquals(
                    actualPrices,
                    expectedPrices,
                    "Products are NOT sorted High to Low!"
            );

            System.out.println("PRODUCT SORTING HIGH TO LOW TEST PASSED!");
            System.out.println("Actual Prices: " + actualPrices);

        } finally {
            driver.quit();
        }
    }

    // TEST 8: Add Product to Cart
    // Purpose: Verify that a user can add Sauce Labs Backpack to cart.
    // Expected Result: Cart badge should display the number 1.

    @Test(priority = 8)
    public void addProductToCartTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            // STEP 1: Open SauceDemo website
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            // STEP 2: Enter username
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(2000);

            // STEP 3: Enter password
            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            // STEP 4: Click login button
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            // STEP 5: Find Sauce Labs Backpack Add to Cart button
            driver.findElement(
                    By.id("add-to-cart-sauce-labs-backpack")
            ).click();

            Thread.sleep(2000);

            // STEP 6: Read cart badge number
            String cartCount = driver.findElement(
                    By.className("shopping_cart_badge")
            ).getText();

            // STEP 7: Verify cart badge shows 1
            Assert.assertEquals(
                    cartCount,
                    "1",
                    "Cart badge should display 1 after adding one product!"
            );

            System.out.println("ADD PRODUCT TO CART TEST PASSED!");
            System.out.println("Cart Badge Count: " + cartCount);

        } finally {
            // Close browser after test
            driver.quit();
        }
    }

    // TEST 9: Verify Product in Cart
    // Purpose: Verify that the selected product appears in the cart.
    // Expected Result: Sauce Labs Backpack should be visible on the cart page.

    @Test(priority = 9)
    public void verifyProductInCartTest() throws InterruptedException {

        WebDriver driver = openBrowser();

        try {
            // STEP 1: Open SauceDemo website
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            // STEP 2: Enter username
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(2000);

            // STEP 3: Enter password
            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(2000);

            // STEP 4: Click login button
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            // STEP 5: Add Sauce Labs Backpack to cart
            driver.findElement(
                    By.id("add-to-cart-sauce-labs-backpack")
            ).click();
            Thread.sleep(2000);

            // STEP 6: Click shopping cart icon
            driver.findElement(
                    By.className("shopping_cart_link")
            ).click();
            Thread.sleep(2000);

            // STEP 7: Get product name displayed in cart
            String actualProductName = driver.findElement(
                    By.className("inventory_item_name")
            ).getText();

            // STEP 8: Verify correct product is displayed
            Assert.assertEquals(
                    actualProductName,
                    "Sauce Labs Backpack",
                    "Expected product was not found in the cart!"
            );

            System.out.println("VERIFY PRODUCT IN CART TEST PASSED!");
            System.out.println("Product Found: " + actualProductName);

        } finally {
            // STEP 9: Close browser
            Thread.sleep(2000);
            driver.quit();
        }
    }
}
