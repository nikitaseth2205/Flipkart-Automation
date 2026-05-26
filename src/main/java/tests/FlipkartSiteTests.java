package tests;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import pages.*;
import utils.Utils;

public class FlipkartSiteTests extends BaseTest {

    @Test
    public void getFlipkartSite(ITestContext context) {
        context.setAttribute("testCaseName", "getFlipkartSite");
        createTest("getFlipkartSite", "This test case for launching the site");
        logger.info("Launching Flipkart Site");
        String url = configFile.getURL();
        driver.get(url);
        Assert.assertEquals(driver.getCurrentUrl(), url, "URLs do not match");
    }

    @Test(dependsOnMethods = {"getFlipkartSite"})
    public void clickOnProduct(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "clickOnProduct");
        createTest("checkProductClickHome", "This test case is for clicking a product on Homepage");
        logger.info("Clicking on a product on Homepage");
        try {
            FlipkartClickProductHome pageFactory = new FlipkartClickProductHome(driver);
            boolean isProductClicked = pageFactory.clickOnProduct();
            Assert.assertTrue(isProductClicked, "Product was not clicked successfully");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"clickOnProduct"})
    public void searchProduct(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "searchProduct");
        createTest("searchProduct", "This test case is for searching a product on search-box");
        logger.info("Searching a product on Search-Box");
        try {
            FlipkartSearchBox pageFactory = new FlipkartSearchBox(driver);
            String product = configFile.getProduct();
            Thread.sleep(2000);
            pageFactory.enterProductName(product);
            pageFactory.clickSearchButton();
            boolean isProductClicked = pageFactory.clickProduct();
            Assert.assertTrue(isProductClicked, "Product was not clicked successfully");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"searchProduct"})
    public void changingPinCode(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "changingPinCode");
        createTest("changingPinCode", "This test case is for changing the pincode");
        logger.info("Changing the pincode");
        try {
            String originalTab = Utils.handleNewTab(driver);
            FlipkartChangePincode pageFactory = new FlipkartChangePincode(driver);
            String pincode = configFile.getPincode();
            pageFactory.enterPincode(pincode);
            Assert.assertTrue(pageFactory.getExpectedText().contains("Delivery"), "Expected text not found: Delivery");
            driver.switchTo().window(originalTab);
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"changingPinCode"})
    public void checkProductImages(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkProductImages");
        createTest("checkProductImages", "This test case is for checking product images");
        logger.info("Iterating on product images");
        try {
            String productLink = configFile.getProductLink();
            driver.get(productLink);
            FlipkartCheckProductImages pageFactory = new FlipkartCheckProductImages(driver);
            boolean isSeen = pageFactory.iterateOverImages();
            Assert.assertTrue(isSeen, "Images were not seen");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"checkProductImages"})
    public void addToCart(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "addToCart");
        createTest("addToCart", "This test case is to Add Product to cart");
        logger.info("Adding a mobile product into cart");
        try {
            FlipkartAddToCart pageFactory = new FlipkartAddToCart(driver);
            boolean isClicked = pageFactory.clickAddToCartButton();
            Assert.assertTrue(isClicked, "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"addToCart"})
    public void placeOrder(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "placeOrder");
        createTest("placeOrder", "This test case is to place order");
        logger.info("Placing the order");
        try {
            FlipkartPlaceOrder pageFactory = new FlipkartPlaceOrder(driver);
            pageFactory.clickOrderButton();
            boolean isClicked = pageFactory.enterEmail();
            Thread.sleep(1000);
            Assert.assertTrue(isClicked, "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }
}
