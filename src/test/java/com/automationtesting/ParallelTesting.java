package com.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ParallelTesting {
	
	WebDriver driver;
	@BeforeMethod
	void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
	}
	
	@AfterMethod
	void tearDown()
	{
		driver.quit();
	}
	
	@Test
	void Login()
	{
		
		driver.findElement(By.id("email")).sendKeys("1234567890");
		driver.findElement(By.id("pass")).sendKeys("Test@123");
		driver.findElement(By.name("login")).click();
//		driver.findElement(By.id("u_0_5_5b")).click();  ---unable to locate login button because of dynamic id generation
		Assert.assertEquals(driver.getTitle(), "The email address or mobile number you entered isn't connected to an account.");
	}
	
	@Test
	void Register() throws InterruptedException 
	{
//		driver.findElement(By.id("u_0_0_1G")).click();---unable to locate login button because of dynamic id generation
//		driver.findElement(By.xpath("//*[@id=\"u_0_0_RN\"]")).click();---unable to locate login button because of dynamic id generation
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		Assert.assertEquals(driver.getTitle(), "The email address or mobile number you entered isn't connected to an account.");

	}

}
