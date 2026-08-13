package com.CommandsInSelenium.CaseStudy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AutomationPracticeTest {
	
	@Test
	public void AutomationPractice() {
		ChromeDriver driver = new ChromeDriver();

        String expectedUrl = "http://automationpractice.com/index.php";
        driver.get(expectedUrl);
        String title = driver.getTitle();

        System.out.println("Page Title: " + title);
        System.out.println("Title Length: " + title.length());

        String actualUrl = driver.getCurrentUrl();

        System.out.println("Current URL: " + actualUrl);


        if(expectedUrl.equals(actualUrl))
        	System.out.println("URL verification successful");
        else
        	System.out.println("Not a desired URL");

        String pageSource = driver.getPageSource();
        System.out.println("Page Source Length: " + pageSource.length());

        List<WebElement> links = driver.findElements(By.tagName("a"));
        
		for (WebElement link : links) {
			System.out.println(link.getAttribute("href"));
		}
		System.out.println(driver.getTitle());
		driver.quit();
	}

}
