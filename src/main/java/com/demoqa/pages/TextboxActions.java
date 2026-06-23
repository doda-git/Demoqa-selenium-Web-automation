package com.demoqa.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.demoqa.locators.TextBoxLocators;
import com.demoqa.utils.WaitUtil;

public class TextboxActions {
	private WebDriver driver;
	TextBoxLocators locators;
	WaitUtil wait;

	public TextboxActions(WebDriver driver) {
		this.driver = driver;
		locators = new TextBoxLocators();
		PageFactory.initElements(driver, locators);
		wait = new WaitUtil(driver);
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void enterFullName(String name) {
		wait.elementToBeClickable(locators.fullNameInput);
		locators.fullNameInput.clear();
		locators.fullNameInput.sendKeys(name);
	}

	public void enterEmail(String email) {
		wait.elementToBeClickable(locators.emailInput);
		locators.emailInput.clear();
		locators.emailInput.sendKeys(email);
	}

	public void enterCurrentAddress(String CurrentAddress) {
		wait.elementToBeClickable(locators.currentAddressInput);
		locators.currentAddressInput.clear();
		locators.currentAddressInput.sendKeys(CurrentAddress);
	}

	public void enterPermanentAddress(String PermanentAddress) {
		wait.elementToBeClickable(locators.permanentAddressInput);
		locators.permanentAddressInput.clear();
		locators.permanentAddressInput.sendKeys(PermanentAddress);
	}

	public void clickSubmit() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", locators.submitButton);
		js.executeScript("arguments[0].click();", locators.submitButton);
	}

	public String normalizeString(String text) {
		if (text == null || text.isBlank()) {
			return text;
		}
		return text.replaceFirst(".*?:\\s*","")
				.replaceAll("\\s+", " ")
				.trim();
	}

	public String getNameOutput() {
		try {
			wait.visibilityOfAllElements(locators.outputSection);
			String name = locators.outputName.getText();
			return normalizeString(name);
		} catch (Exception e) {
			return null;
		} 
	}

	public String getEmailOutput() {
		try {
			wait.visibilityOfAllElements(locators.outputSection);
			String email = locators.outputEmail.getText();
			return normalizeString(email);
		} catch (Exception e) {
			return null;
		}

	}

	public String getCurrentAddressOutput() {
		try {
			wait.visibilityOfAllElements(locators.outputSection);
			String currentAddress = locators.outputCurrentAddress.getText();
			return normalizeString(currentAddress);
		} catch (Exception e) {
			return null;
		}

	}

	public String getPermanentAddressOutput() {
		try {
			wait.visibilityOfAllElements(locators.outputSection);
			String permanentAddress = locators.outputPermanentAddress.getText();
			return normalizeString(permanentAddress);
		} catch (Exception e) {
			return null; 
		}

	}

	public boolean isNameOutputPresent() {
		return !driver.findElements(locators.outputNameLocator).isEmpty();
	}

	public boolean isEmailOutputPresent() {
		return !driver.findElements(locators.outputEmailLocator).isEmpty();
	}

	public boolean isCurrentOutputPresent() {
		return !driver.findElements(locators.outputCurrentAddressLocator).isEmpty();
	}

	public boolean isPermanentOutputPresent() {
		return !driver.findElements(locators.outputPermanentAddressLocator).isEmpty();
	}

	public boolean isOutputSectionPresent() {
		try {
			wait.visibilityOfAllElements(locators.outputSection);
			return !locators.outputSection.isEmpty();
		}catch(Exception e) {
			return false; 
		}
	}
}
