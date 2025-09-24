package com.makemyTrip;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MakeMyTripAutomation {

	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.makemytrip.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		By closeModalButtonLocator = By.xpath("//span[@data-cy='closeModal']");
		WebElement closeModalButton = wait.until(ExpectedConditions.elementToBeClickable(closeModalButtonLocator));
		closeModalButton.click();

		By forCityLabelLocator = By.xpath("//label[@for=\"fromCity\"]");
		WebElement forCityLabelButton = wait.until(ExpectedConditions.visibilityOfElementLocated(forCityLabelLocator));
		forCityLabelButton.click();

		// input[@placeholder="From"]

		By forCityInputTextboxLocator = By.xpath("//input[@placeholder=\"From\"]");
		WebElement forCityInputTextbox = wait
				.until(ExpectedConditions.visibilityOfElementLocated(forCityInputTextboxLocator));
		forCityInputTextbox.sendKeys("Pune");

		By fromCitySuggestionListLocator = By.xpath(
				"//p[contains(text(),'SUGGESTIONS ')]/ancestor::div[contains(@class,'react-autosuggest')]/ul/li");

		Boolean state = wait.until(
				ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(fromCitySuggestionListLocator),
						ExpectedConditions.numberOfElementsToBeLessThan(fromCitySuggestionListLocator, 12)));

		List<WebElement> forCitySuggestionList = null;

		if (state) {
			forCitySuggestionList = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(fromCitySuggestionListLocator));
		}

		for (WebElement suggestion : forCitySuggestionList) {
			System.out.println(suggestion.getText());
		}

		forCitySuggestionList.get(0).click();

		By toCityLabelLocator = By.xpath("//label[@for='toCity']");
		WebElement toCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLabelLocator));
		toCityLabel.click();

		By toCityTextboxLocator = By.xpath("//input[@placeholder='To']");
		WebElement toCityTextbox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityTextboxLocator));
		toCityTextbox.sendKeys("Hydrabad");

		By toCitySuggestionListLocator = By.xpath(
				"//p[contains(text(),'SUGGESTIONS ')]/ancestor::div[contains(@class,'react-autosuggest')]/ul/li");

		boolean state1 = wait.until(
				ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(toCitySuggestionListLocator),
						ExpectedConditions.numberOfElementsToBeLessThan(toCitySuggestionListLocator, 12)));

		List<WebElement> toCitySuggestionList = null;
		if (state1) {
			toCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(toCitySuggestionListLocator));
		}
		toCitySuggestionList.get(0).click();
		
		LocalDate targetDate= LocalDate.now();
		targetDate=targetDate.plusDays(5);
		String targetMonth= targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int targetYear= targetDate.getYear();
		int targetDay= targetDate.getDayOfMonth();

		By calendarMonthLocator = By.xpath("//div[contains(text(),'"+targetMonth+" "+targetYear+"')]/ancestor::div[@class='DayPicker-Month']");
		WebElement calendarMonth = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarMonthLocator));
		
		By dateLocator= By.xpath(".//p[text()='"+targetDay+"']/ancestor::div[contains(@class,'DayPicker-Day')]");
		WebElement date= calendarMonth.findElement(dateLocator);
		date.click();
	}
}
