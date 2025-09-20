package com.digit.mainportal;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.testng.AllureTestNg;

@Listeners({AllureTestNg.class})
public class LoginTests extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws Exception {
		String path = "D:\\TestData\\loginTest.xlsx"; 
		return ExcelUtils.getSheetData(path, "Sheet1");
	}

	@Test(dataProvider = "loginData")
	public void testLoginFromExcel(String username, String password) {
		LoginPage login = new LoginPage(driver);
		login.signIn();
		login.enterUsername(username);
		login.enterPassword(password);
		System.out.println("Trying login with Username: '" + username + "' and Password: '" + password + "'");
		login.clicklogin();
	}

	@Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify valid login works with correct credentials")
    @Story("User Login")
	public void testValidLogin() {
		LoginPage login = new LoginPage(driver);
		login.signIn();
		login.enterUsername("gantsogsw@gmail.com");
		login.enterPassword("12345678");
		login.clicklogin();
		boolean isVisible = driver.findElement(By.cssSelector("p.MuiTypography-body1.css-pkayso")).isDisplayed();
		Assert.assertTrue(isVisible, "Lastname of the user should be visible on the page.");
	}


	@Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify error shown for invalid password")
    @Story("User Login")
	public void testInvalidPassword() {
		LoginPage login = new LoginPage(driver);
		login.signIn();
		login.enterUsername("bold1202@gmail.com");
		login.enterPassword("12345678");
		login.clicklogin();
		Assert.assertTrue(login.getErrorMessage().contains("Нэвтрэх нэр эсвэл нууц үг буруу байна"),
				"Error should appear");
	}

	@Test
	public void testEmptyFields() {
		LoginPage login = new LoginPage(driver);
		login.signIn();
		login.clicklogin();
		Assert.assertTrue(login.getErrorMessageEmail().contains("required"), "Email validation should show");
		Assert.assertTrue(login.getErrorMessagePassword().contains("specify your password"),
				"PAssword validation should show");

	}

	@Test
	public void testForgotPassword() {
		LoginPage login = new LoginPage(driver);
		login.signIn();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement forgotpass = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Нууц үгээ мартсан уу?']")));

		forgotpass.click();
		String currentUrl = driver.getCurrentUrl();
		System.out.print(currentUrl);
		Assert.assertEquals(currentUrl, "https://digit.mn/forgot-password");
		
	}

	@Test
	public void testSignUpLink() {
		LoginPage login = new LoginPage(driver);
		login.signIn();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement signup = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Бүртгүүлэх']")));
		signup.click();

	}
}
