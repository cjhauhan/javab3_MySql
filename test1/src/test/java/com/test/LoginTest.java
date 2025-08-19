package com.test;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.assertEquals;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.beust.jcommander.Parameter;

import pages.HomePage;
import pages.LoginPage;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@Test(dataProvider = "testData")
	public void testStandardUserLogin(String username, String password) throws Exception {
		// Create an instance of the page class

		try {
			// Perform actions using page methods
			loginPage.enterUsername(username);  // userName comming from super class via inheritance
			loginPage.enterPassword(password); // similarly password
			loginPage.clickLogin();
			homePage.verifyHomePage("Products");
		} catch (Exception e) {

		}
	}

	@Test(enabled = false,description =  "Verify Problem user")
	public void testLoginProblemUser() throws Exception {
		// Create an instance of the page class
		LoginPage loginPage = new LoginPage(driver);
		HomePage homePage = new HomePage(driver);
		try {
			// Perform actions using page methods
			loginPage.enterUsername("problem_user");
			loginPage.enterPassword("secret_sauce");
			loginPage.clickLogin();
			homePage.verifyHomePage("Products");
		} catch (Exception e) {

		}
	}

}
