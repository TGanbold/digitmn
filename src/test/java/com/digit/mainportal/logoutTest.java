package com.digit.mainportal;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class logoutTest extends BaseTest {

	@Test
	public void logoutTest() {

		LoginPage login = new LoginPage(driver);
		login.signIn();
		HomePage home = login.login("gantsogsw@gmail.com", "12345678");
		login.clicklogin();

		Assert.assertTrue(home.isProfileVisible(), "Profile should be visible after login");

		home.logout();

		Assert.assertFalse(home.isProfileVisible(), "Profile should not be visible after logout");
	}
}
