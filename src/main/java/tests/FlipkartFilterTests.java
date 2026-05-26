package tests;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import pages.*;

public class FlipkartFilterTests extends BaseTest {

    @Test
    public void sortProduct(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "sortProduct");
        createTest("sortProduct", "This test case is to sort product based on price");
        logger.info("Sorting products from Low To High Prices");
        try {
            String filterLink = configFile.getFilterLink();
            driver.get(filterLink);
            FlipkartSortFilter pageFactory = new FlipkartSortFilter(driver);
            Assert.assertTrue(pageFactory.applySortLowToHigh(), "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"sortProduct"})
    public void applyPriceFilter(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "applyPriceFilter");
        createTest("applyPriceFilter", "This test case is to apply price filter");
        logger.info("Applying the price filter on search results");
        try {
            FlipkartPriceFilters pageFactory = new FlipkartPriceFilters(driver);
            Assert.assertTrue(pageFactory.priceTag(), "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"applyPriceFilter"})
    public void applyBrandFilter(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "applyBrandFilter");
        createTest("applyBrandFilter", "This test case is to apply brand filter");
        logger.info("Applying the brand filter on search results");
        try {
            FlipkartBrandFilters pageFactory = new FlipkartBrandFilters(driver);
            Assert.assertTrue(pageFactory.brandFilter(), "Filter was not selected");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"applyBrandFilter"})
    public void applyRatingFilter(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "applyRatingFilter");
        createTest("applyRatingFilter", "This test case is to apply rating filter");
        logger.info("Applying the rating filter on search results");
        try {
            FlipkartRatingFilters pageFactory = new FlipkartRatingFilters(driver);
            Assert.assertTrue(pageFactory.ratingFilter(), "Filter was not selected");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"applyRatingFilter"})
    public void applyBatteryCapacityFilter(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "applyBatteryCapacityFilter");
        createTest("applyBatteryCapacityFilter", "This test case is to apply Battery Capacity filter");
        logger.info("Applying the Battery Capacity filter on search results");
        try {
            FlipkartBatteryFilter pageFactory = new FlipkartBatteryFilter(driver);
            Assert.assertTrue(pageFactory.selectBatteryCapacity(), "Filter was not selected");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }
}
