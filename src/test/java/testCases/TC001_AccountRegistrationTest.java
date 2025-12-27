package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups = {"Regression", "Master"})
	public void verify_account_registration() {

		// logger.info("***** Testcase 'TC001_AccountRegistrationTest' execution is
		// initiated *****");
		// logger.debug("This is a Debug log message");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			// logger.info("Clicked on MyAccount Link.. ");

			hp.clickRegister();
			// logger.info("Clicked on Register Link.. ");

			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);

			// logger.info("Registering the customer by providing the necessary details...
			// ");
			regPage.setFirstName(randomeString().toUpperCase());
			regPage.setLastName(randomeString().toUpperCase());
			regPage.setEmail(randomeString() + "@gmail.com");
			regPage.setTelephone(randomeNumber());
			String password = randomeAlphaNumeric();

			regPage.setPassword(password);
			regPage.setConfirmPassword(password);

			regPage.setPrivacyPolicy();
			regPage.clickContinue();

			// logger.info("Validating the Confirmation message...");
			String confMsg = regPage.getConfirmationMsg();
			Assert.assertEquals(confMsg, "Your Account Has Been Created!");
		} catch (Exception e) {
			// logger.error("test Failed: " + e.getMessage());
			Assert.fail("Test Failed: " + e.getMessage());
		} finally {
			// logger.info("***** Testcase 'TC001_AccountRegistrationTest' execution is
			// completed *****");
		}

	}

}
