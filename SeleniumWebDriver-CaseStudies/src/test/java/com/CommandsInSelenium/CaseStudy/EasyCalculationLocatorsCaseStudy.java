package com.CommandsInSelenium.CaseStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EasyCalculationLocatorsCaseStudy {
	
	WebDriver driver;
	String baseurl = "https://www.login.hiox.com/register?referrer=easycalculation.com";
	
	@Test(priority = 0)
	public void IdNameXpath() {
		    driver = new ChromeDriver();
			driver.navigate().to(baseurl);
			driver.manage().window().maximize();
			
			driver.findElement(By.name("name")).sendKeys("Jadhav Avinash");
			driver.findElement(By.name("email")).sendKeys("luckyavinash2005@gmail.com");
			driver.findElement(By.name("password")).sendKeys("Password123");
			driver.findElement(By.name("confirm_pass")).sendKeys("Password123");

			

	        String pageTitle = driver.getTitle();
	        System.out.println("Page Title: " + pageTitle);

	        String pageSource = driver.getPageSource();

	        System.out.println("Page Source:");
	        System.out.println(pageSource);

	        int pageSourceLength = pageSource.length();

	        System.out.println("Page Source Length: " + pageSourceLength);
			
			driver.quit();
			
		}

}
