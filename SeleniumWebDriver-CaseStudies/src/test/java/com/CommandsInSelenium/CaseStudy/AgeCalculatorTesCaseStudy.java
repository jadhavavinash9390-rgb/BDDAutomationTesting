package com.CommandsInSelenium.CaseStudy;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AgeCalculatorTesCaseStudy {
	
	WebDriver driver;
	String baseurl = "https://www.easycalculation.com/";
	
	@Test(priority = 0)
	public void IdNameXpath() throws Exception {
		    driver = new ChromeDriver();
			driver.navigate().to(baseurl);
			driver.manage().window().maximize();
			
			Thread.sleep(5000);
			
			driver.get("https://www.easycalculation.com/index.php");
			
			driver.findElement(By.linkText("Age Calculator")).click();
			List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	}

}
