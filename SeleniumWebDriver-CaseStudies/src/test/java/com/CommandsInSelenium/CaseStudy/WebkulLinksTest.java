package com.CommandsInSelenium.CaseStudy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WebkulLinksTest {
	
	@Test(priority = 1)
    public void WebkulLinks() {

        ChromeDriver driver = new ChromeDriver();

        driver.get("https://store.webkul.com");
        driver.manage().window().maximize();

        String BrowserTitle = driver.getTitle();
        System.out.println("Page Title: " + BrowserTitle);
        
        List<WebElement> links = driver.findElements(By.tagName("a"));
        
        System.out.println("Number of Links: " + links.size());
        System.out.println("========== ALL LINKS ==========");

        for (WebElement link : links) {
            System.out.println(link.getText());
        }

        driver.quit();
    }

}
