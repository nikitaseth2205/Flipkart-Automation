package tests;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import pages.*;

public class FlipkartCategoryTests extends BaseTest {

    @Test
    public void checkMenApparel(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkMenApparel");
        createTest("checkMenApparel", "This test case is to check Men jackets products");
        logger.info("Checking Men jacket products");
        try {
            FlipkartMenApparel pageFactory = new FlipkartMenApparel(driver);
            pageFactory.handleMenApparelAction();
            Assert.assertTrue(pageFactory.getHeading().contains("Men's Jackets"), "Expected text not found: Men's Jackets");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"checkMenApparel"})
    public void checkFurniture(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkFurniture");
        createTest("checkFurniture", "This test case is to check furniture products");
        logger.info("Checking Furniture products");
        try {
            FlipkartFurnitureProducts pageFactory = new FlipkartFurnitureProducts(driver);
            pageFactory.checkBlankets();
            Assert.assertTrue(pageFactory.getHeading().contains("Blankets"), "Expected text not found: Blankets");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"checkFurniture"})
    public void checkOfferZone(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkOfferZone");
        createTest("checkOfferZone", "This test case is to check Offer-Zone Section");
        logger.info("Checking Offer-Zone Products on Flipkart");
        try {
            FlipkartOfferZonePage pageFactory = new FlipkartOfferZonePage(driver);
            pageFactory.clickOfferZone();
            Thread.sleep(2000);
            pageFactory.clickSportsWear();
            Assert.assertTrue(pageFactory.getHeading().contains("Sports Casual Shoes Women's Footwear"), "Expected text not found: Sports Casual Shoes Women's Footwear");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test
    public void checkGrocerySection(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkGrocerySection");
        createTest("checkGrocerySection", "This test case is to check Grocery Store of Flipkart");
        logger.info("Checking Grocery Section of Flipkart");
        try {
            FlipkartGroceryPage pageFactory = new FlipkartGroceryPage(driver);
            driver.get(configFile.getGroceryLink());
            pageFactory.clickGrocery();
            Assert.assertTrue(pageFactory.getHeading().contains("Vermicelli"), "Expected text not found: Vermicelli");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"checkGrocerySection"})
    public void checkMyCart(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkMyCart");
        createTest("checkMyCart", "This test case is to check my Cart");
        logger.info("Checking my flipkart Cart");
        try {
            FlipkartCheckCart pageFactory = new FlipkartCheckCart(driver);
            pageFactory.clickCartButton();
            Assert.assertTrue(pageFactory.getHeading().contains("New Delhi - 110010"), "Expected text not found: New Delhi - 110010");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"checkMyCart"})
    public void checkFlights(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "checkFlights");
        createTest("checkFlights", "This test case is to check Flight Booking Section");
        logger.info("Checking Flight section on flipkart Cart");
        try {
            driver.get(configFile.getFlightLink());
            FlipkartFlightPage pageFactory = new FlipkartFlightPage(driver);
            pageFactory.enterDepartureCity(configFile.getDepCity());
            pageFactory.selectCity(configFile.getCity());
            pageFactory.enterArrivalCity(configFile.getArrCity());
            Assert.assertTrue(pageFactory.searchFlights(), "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }
}
