package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.sql.*;

import pages.HomePage;
import pages.LoginPage;

public class BaseTest {
	WebDriver driver;
	LoginPage loginPage;
	HomePage homePage;
	Connection connection;
	String userName;
	String password;

	@BeforeMethod
	public void setUpEnv() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/galgotia", "root", "Chauhan@6386");
			System.out.println("connection made");
			Statement stmt = connection.createStatement();
			System.out.println("statement created");
			ResultSet rs = stmt.executeQuery("select * from user");
			System.out.println("data loaded");
			rs.next();
			userName = rs.getString(1);
			System.out.println(userName);
			password = rs.getString(2);
			System.out.println(password);
		} catch (Exception e) {
			System.out.println("driver issue and not loaded in memory");
		}

		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.manage().window().maximize();
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
