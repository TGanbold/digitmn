package com.digit.mainportal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By profileName = By.cssSelector("p.MuiTypography-body1.css-pkayso");
    private By menuButton = By.cssSelector("[data-testid='ChevronLeftIcon']");
    private By logoutOption = By.xpath("/html/body/div[2]/div[3]/li[2]/p");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Check if profile is visible (logged in)
    public boolean isProfileVisible() {
        try {
            WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(profileName));
            return profile.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Perform logout
    public void logout() {
        // Open menu
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        menu.click();

        // Click logout option
        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(logoutOption));
        logoutBtn.click();

        // Wait until profile is gone
        wait.until(ExpectedConditions.invisibilityOfElementLocated(profileName));
    }
}
