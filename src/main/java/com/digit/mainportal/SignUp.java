package com.digit.mainportal;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUp {
	private WebDriver driver;

	private By lastnameField = By.name("lastname");
	private By firstnameField = By.name("firstname");
	private By emailField = By.name("email");
	private By phoneField = By.name("phone");
	private By passwordField = By.name("password");
	private By confirmPasswordField = By.name("confirmPassword");
	private By agreed = By.name("agreed");
	private By submitButton = By.cssSelector("button[type='submit']");
	private By sigUpWindow = By.linkText("Бүртгүүлэх");

	public SignUp(WebDriver driver) {
		super();
		this.driver = driver;
	}

	// clicking signup link from the home page
	public void sigUpWindow() {
		driver.findElement(sigUpWindow).click();
	}

	public void enterLastname(String lastname) {
		driver.findElement(lastnameField).sendKeys(lastname);
	}

	public void enterFirstname(String firstname) {
		driver.findElement(firstnameField).sendKeys(firstname);
	}

	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}

	public void enterPhone(String phone) {
		driver.findElement(phoneField).sendKeys(phone);
	}

	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}

	public void enterConfirmPassword(String password) {
		driver.findElement(confirmPasswordField).sendKeys(password);
	}

	public void signUpButton() {
		driver.findElement(submitButton).click();
	}

	// check the box for the terms and conditions
	public void checkAgree() {
		WebElement checkbox = driver.findElement(agreed);
		if (!checkbox.isSelected())
			checkbox.click();
	}

	// checking email format
	public String getEmailError() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement error = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@id='mui-4-label']/../../h6[last()]")));
		return error.getText();
	}

	// checking phone format
	public String getPhoneError() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement error = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@id='mui-5-label']/../../h6[last()]")));
		return error.getText();
	}

	// checking if required fields having inputs
	public List<String> requiredFields() {
		List<String> errormsg = new ArrayList<>();
		List<WebElement> elements = driver.findElements(By.xpath("//label[contains(text(), '*')]"));
		for (WebElement e : elements) {
			errormsg.add(e.findElement(By.xpath("../../h6[last()]")).getText());
		}
		return errormsg;

	}
}