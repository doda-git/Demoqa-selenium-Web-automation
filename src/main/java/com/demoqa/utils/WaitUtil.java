package com.demoqa.utils;

import java.time.Duration;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {
	// private WebDriver driver;
	private WebDriverWait wait;

	public WaitUtil(WebDriver driver) {
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	}

	public WebElement elementToBeClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public WebElement visibilityOfElement(WebElement element) {

		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	public List<WebElement> visibilityOfAllElements(List<WebElement> outputSection) {
		
		return wait.until(ExpectedConditions.visibilityOfAllElements(outputSection));

	}
}
