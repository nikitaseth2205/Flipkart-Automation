package tests;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import pages.*;

public class FlipkartAccountTests extends BaseTest {

    @Test
    public void registerUser(ITestContext context) throws InterruptedException {
        context.setAttribute("testCaseName", "registerUser");
        createTest("registerUser", "This test case is for Register functionality");
        logger.info("Trying to sign up as a new user");
        try {
            FlipkartRegister pageFactory = new FlipkartRegister(driver);
            driver.get(configFile.getRegisterLink());
            pageFactory.handleActionChain();
            pageFactory.clickEmailBox();
            pageFactory.enterPhoneNumber(configFile.getPhoneNo());
            pageFactory.clickSubmitButton();
            pageFactory.enterOTP();
            Assert.assertTrue(pageFactory.clickSignup(), "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }

    @Test(dependsOnMethods = {"registerUser"})
    public void checkLogin(ITestContext context) throws Exception {
        context.setAttribute("testCaseName", "checkLogin");
        createTest("checkLogin", "This test case for checking Login functionality");
        logger.info("Checking Login Functionality on Flipkart Site");
        try {
            driver.get(configFile.getLoginLink());
            FlipkartLoginPage pageFactory = new FlipkartLoginPage(driver);
            pageFactory.clickEmailBox();
            pageFactory.enterLoginEmail(configFile.getEmail());
            pageFactory.clickSubmitBox();
            String otp = pageFactory.generateOTP();
            Assert.assertTrue(pageFactory.enterOTPBox(otp), "Button was not clicked");
        } catch (Exception e) {
            test.fail("Exception occurred: " + e.getMessage());
            throw e;
        }
    }
}
