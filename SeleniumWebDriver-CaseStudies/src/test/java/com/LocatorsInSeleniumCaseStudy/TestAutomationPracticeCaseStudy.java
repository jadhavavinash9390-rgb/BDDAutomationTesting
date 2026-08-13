package com.LocatorsInSeleniumCaseStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestAutomationPracticeCaseStudy {
	
	WebDriver driver;
	String baseurl = "https://testautomationpractice.blogspot.com/";
	
	@Test(priority = 0)
	public void IdNameXpath() {
		    driver = new ChromeDriver();
			driver.navigate().to(baseurl);
			driver.manage().window().maximize();
			
			driver.findElement(By.id("name")).sendKeys("Jadhav Avinash");
			driver.findElement(By.id("email")).sendKeys("luckyavinash2005@gmail.com");
			driver.findElement(By.id("phone")).sendKeys("9390185146");
			driver.findElement(By.id("textarea")).sendKeys("Bangalore, Karnataka");
			
			driver.findElement(By.xpath("//label[normalize-space()='Male']")).click();
			driver.findElement(By.xpath("//label[normalize-space()='Female']")).click();
			driver.findElement(By.xpath("//button[@class='submit-btn']")).click();

			
			 // 3. Print Page Title
	        String pageTitle = driver.getTitle();
	        System.out.println("Page Title: " + pageTitle);

	        // 4. Get Page Source
	        String pageSource = driver.getPageSource();

	        System.out.println("Page Source:");
	        System.out.println(pageSource);
	        
	        // Page Source Length
	        int pageSourceLength = pageSource.length();

	        System.out.println("Page Source Length: " + pageSourceLength);
			
			driver.quit();
			
		}

}
