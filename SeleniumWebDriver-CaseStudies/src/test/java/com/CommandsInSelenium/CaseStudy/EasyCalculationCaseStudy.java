package com.CommandsInSelenium.CaseStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EasyCalculationCaseStudy {
	
	WebDriver driver;
	String baseurl = "https://www.easycalculation.com/";
	
	@Test(priority = 0)
	public void IdNameXpath() {
		    driver = new ChromeDriver();
			driver.navigate().to(baseurl);
			driver.manage().window().maximize();
			
			driver.findElement(By.id("googleSearchId")).sendKeys("Bangalore");
			driver.findElement(By.xpath("//button[@class='search_button']")).click();

			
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
