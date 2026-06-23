package com.demoqa.locators;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxLocators {
/*
	public TextBoxLocators(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}*/

	@FindBy(id = "userName")
	public WebElement fullNameInput;

	@FindBy(id = "userEmail")
	public WebElement emailInput;

	@FindBy(id = "currentAddress")
	public WebElement currentAddressInput;

	@FindBy(id = "permanentAddress")
	public WebElement permanentAddressInput;

	@FindBy(id = "submit")
	public WebElement submitButton;

	@FindBy(id = "name")
	public WebElement outputName;
	public By outputNameLocator = By.id("name"); 

	@FindBy(id = "email")
	public WebElement outputEmail;
	public By outputEmailLocator = By.id("email");

	@FindBy(css = "#currentAddress.mb-1")
	public WebElement outputCurrentAddress;
	public By outputCurrentAddressLocator = By.cssSelector("#output #currentAddress.mb-1");

	@FindBy(css = "#permanentAddress.mb-1")
	public WebElement outputPermanentAddress;
	public By outputPermanentAddressLocator = By.cssSelector("#output #permanentAddress.mb-1");
	
	@FindBy(css = "div#output > div.col-md-12 > p")
	public List <WebElement> outputSection;

}
