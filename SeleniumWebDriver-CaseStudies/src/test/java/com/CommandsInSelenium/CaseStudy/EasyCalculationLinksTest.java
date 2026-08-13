package com.CommandsInSelenium.CaseStudy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EasyCalculationLinksTest {
	
	@Test(priority = 1)
    public void EasyCalculationLinks() {

        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.easycalculation.com/");
        driver.manage().window().maximize();

        driver.findElement(By.linkText("Calculator")).click();

        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Number of Links: " + links.size());

        for (WebElement link : links) {
            System.out.println(link.getText());
        }

        driver.quit();
    }

}
