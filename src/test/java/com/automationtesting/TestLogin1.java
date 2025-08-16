package com.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TestLogin1 {

	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		System.out.println("Driver initialized: " + (driver != null));
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.quit();
	}
	
	@Test(groups = "Smoke")
	void testTile() {
		
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		Assert.assertEquals(driver.getTitle(),"Logged In Successfully | Practice Test Automation");
//		Assert.assertEquals(driver.getTitle(), "Welcome!!");  getting failure after multiple assertion	
		System.out.println("Test Title");
	}
	
	@Test(groups = "Sanity")
	public void testURL()
	{
		
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		Assert.assertEquals(driver.getCurrentUrl(),"https://practicetestautomation.com/logged-in-successfully/");
		
		
		System.out.println(driver.getCurrentUrl());
	}
	
	@Test(groups = "Smoke")
	void testText()
	{
			driver.findElement(By.id("username")).sendKeys("student");
			driver.findElement(By.id("password")).sendKeys("Password123");
			driver.findElement(By.id("submit")).click();
			
			String ActualText = driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/p[1]/strong")).getText();
			System.out.println(ActualText);
			Assert.assertEquals(ActualText,"welcome");
		System.out.println("Test Text");
	}

}
