package com.digit.mainportal;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmailValidationTests extends BaseTest {

	// Check if email format is valid
	@Test
	public void testInvalidEmailFormat() {
		SignUp signup = new SignUp(driver);
		signup.sigUpWindow();
		signup.enterEmail("hfhff");
		signup.checkAgree();
		signup.signUpButton();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement errorMsg = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@for='mui-4']/following::h6[1]")));

		System.out.println("Error message: " + errorMsg.getText());
		Assert.assertEquals(errorMsg.getText(), "Цахим шууданг зөв форматаар оруулна уу");
	}

	// Check if phone format is valid
	@Test
	public void testInvalidPhoneFormat() {
		SignUp signup = new SignUp(driver);
		signup.sigUpWindow();
		signup.enterPhone("35078");
		signup.checkAgree();
		signup.signUpButton();

		FluentWait<WebDriver> wait = null;

		WebElement errorMsg = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@for='mui-5']/following::h6[1]")));

		System.out.println("Error message: " + errorMsg.getText());
		Assert.assertTrue(errorMsg.getText().contains("оронтой тоо"));
	}

	// clicking forgot password link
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

	// clicking signup link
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