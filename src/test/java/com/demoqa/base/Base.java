package com.demoqa.base;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.github.bonigarcia.wdm.WebDriverManager;

//demoqa
public class Base {
	protected WebDriver driver;
	@BeforeClass
	public void setup() {
	WebDriverManager.firefoxdriver().setup();
	driver= new FirefoxDriver();
	driver.manage().window().maximize();
	}

	@AfterClass
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}

	
}
