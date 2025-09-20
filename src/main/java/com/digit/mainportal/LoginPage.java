package com.digit.mainportal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
	private WebDriver driver;

	private By signInLink = By.linkText("Нэвтрэх");
	private By usernameField = By.name("email");
	private By passwordField = By.name("password");
	private By loginButton = By.cssSelector("button[type='submit']");
	private By errorMessage = By.xpath("//div[contains(@class,'MuiAlert-message')]");
	private By errorMessageEmail = By
			.xpath("//p[contains(@class,'MuiFormHelperText-root') and text()='Email is required.']");
	private By errorMessagePassword = By
			.xpath("//p[contains(@class,'MuiFormHelperText-root') and text()='Please specify your password']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;

	}

	// opening login page
	public void signIn() {
		driver.findElement(signInLink).click();
	}

	// entering username
	public void enterUsername(String username) {
		driver.findElement(usernameField).sendKeys(username);
	}

	// entering password
	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}

	// click login button
	public void clicklogin() {
		driver.findElement(loginButton).click();
	}

	// getting error message after invalid login input
	public String getErrorMessage() {
		return driver.findElement(errorMessage).getText();
	}

	// getting invalid email error message
	public String getErrorMessageEmail() {
		return driver.findElement(errorMessageEmail).getText();
	}

	// getting invalid password error message
	public String getErrorMessagePassword() {
		return driver.findElement(errorMessagePassword).getText();
	}

	// sending login inputs
	public HomePage login(String username, String password) {
		driver.findElement(usernameField).sendKeys(username);
		driver.findElement(passwordField).sendKeys(password);
		return new HomePage(driver);

	}
}
