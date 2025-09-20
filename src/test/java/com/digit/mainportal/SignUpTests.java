package com.digit.mainportal;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import net.bytebuddy.build.Plugin.Engine.PoolStrategy.Eager;

public class SignUpTests extends BaseTest {

	@Test
	private void TestValidSignup() {
		SignUp signup =  new SignUp(driver);
		signup.sigUpWindow();		
		signup.enterLastname("amar");
		signup.enterFirstname("bold");
		signup.enterEmail("amarbold2479@gmail.com");
		signup.enterPhone("99170245");
		signup.enterPassword("Amrb24!@bo");
		signup.enterConfirmPassword("Amrb24!@bo");
		signup.checkAgree();
		signup.signUpButton();
		
	}
		
	@Test
	public void testRequiredFields() {
		SignUp signup =  new SignUp(driver);
		signup.sigUpWindow();
		signup.signUpButton();
		
		for (String e : signup.requiredFields()){ 
			 System.out.println(e);
			 Assert.assertTrue(e.contains("заавал бөглөх ёстой"));
		}
}
	
	@Test
	public void testEmailFormat() {
		SignUp signup =  new SignUp(driver);
		signup.sigUpWindow();
		signup.enterEmail("amarbold2479@gmail");
		signup.signUpButton();
		String helpertext = signup.getEmailError();
		Assert.assertTrue(helpertext.contains("Цахим шууданг зөв форматаар оруулна уу"));
	}

	@Test
	public void testPhoneFormat() {
		SignUp signup =  new SignUp(driver);
		signup.sigUpWindow();
		signup.enterPhone("32075");
		signup.signUpButton();
		String helpertext = signup.getPhoneError();
		Assert.assertTrue(helpertext.contains("8 оронтой тоо байх шаардлагатай"));
	}
}
