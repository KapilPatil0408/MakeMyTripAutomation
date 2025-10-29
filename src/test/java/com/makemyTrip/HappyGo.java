package com.makemyTrip;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HappyGo {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");

		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();

		driver.get("https://www.happyeasygo.com/flight/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		By searchButtonLocator = By.xpath("//div[@class='sfp-submit']");
		WebElement searchButton = wait.until(ExpectedConditions.visibilityOfElementLocated(searchButtonLocator));
		
		searchButton.click();
		
		By farePriceLocator= By.xpath("//span[@class=\"price-from-second\"]");
		List<WebElement> farePrice= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(farePriceLocator));
		
		List<Integer> priceP= new ArrayList<>();
		for(WebElement ele: farePrice) {
			int price= Integer.parseInt(ele.getText().split(" ")[1].replaceAll("[^0-9]", ""));
			priceP.add(price);
		}
		
		Collections.sort(priceP);
		
		for(int pricePrint: priceP) {
			System.out.println(pricePrint);
		}
	}

}
