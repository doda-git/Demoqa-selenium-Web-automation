package com.demoqa.tests;

import java.io.IOException;
import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.demoqa.base.Base;
import com.demoqa.pages.TextboxActions;
import com.demoqa.utils.ExcelUtil;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("DemoQA Forms")
@Feature("Text Box")
public class TextBoxTest extends Base {
	public TextboxActions textbox;

	@BeforeMethod
	public void testSetup() {
		driver.get("https://demoqa.com/text-box");
		textbox = new TextboxActions(driver);
	}

	public WebDriver getDriver() {
		return textbox.getDriver();
	}

	@DataProvider(name = "textBoxData")
	public Object[][] getTextBoxData() throws IOException {
		String filePath = System.getProperty("user.dir") + "/src/test/resources/Test Case Report.xlsx";
		Object[][] raw = ExcelUtil.getExcelData(filePath, "Test-Data");
		return Arrays.stream(raw).filter(row -> row[0] != null && !row[0].toString().isBlank())
				.toArray(Object[][]::new);
	}

	@Test(dataProvider = "textBoxData")
	@Story("Form submission validation")
	@Description("Verifies text box form for valid and invalid inputs")
	@Severity(SeverityLevel.CRITICAL)
	public void verifyTextBoxForm(String tcId, String name, String email, String currentAddress,
			String permanentAddress, String scenarioType, String targetFields) {
		Allure.parameter("TC ID", tcId);
		Allure.parameter("Scenario", scenarioType);
		Allure.parameter("Target Field", targetFields);

		if (!name.isBlank()) {
			textbox.enterFullName(name);
		}

		if (!email.isBlank()) {
			textbox.enterEmail(email);
		}

		if (!currentAddress.isBlank()) {
			textbox.enterCurrentAddress(currentAddress);
		}

		if (!permanentAddress.isBlank()) {
			textbox.enterPermanentAddress(permanentAddress);
		}

		textbox.clickSubmit();
		System.out.println("Executing: " + tcId + ", " + scenarioType + ", " + targetFields);
		switch (scenarioType.toLowerCase()) {
		case "valid" -> {
			if ("fullname".equalsIgnoreCase(targetFields)) {
				if (textbox.isNameOutputPresent() == true) {
					Assert.assertEquals(textbox.getNameOutput(), textbox.normalizeString(name),
							"Value mismatch: " + name);
				} else {
					Assert.assertTrue(textbox.isNameOutputPresent(),"Input value not present");
				} 
			}

			else if ("email".equalsIgnoreCase(targetFields)) {
				if (textbox.isEmailOutputPresent() == true) {
					Assert.assertEquals(textbox.getEmailOutput(), textbox.normalizeString(email),
							"Value mismatch: " + email);
				} else {
					Assert.assertTrue(textbox.isEmailOutputPresent(),"Input value not present");
				} 
			}

			else if ("current".equalsIgnoreCase(targetFields)) {
				if (textbox.isCurrentOutputPresent() == true) {
					Assert.assertEquals(textbox.getCurrentAddressOutput(), textbox.normalizeString(currentAddress),
							"Value mismatch: " + currentAddress); 
				} else {
					Assert.assertTrue(textbox.isCurrentOutputPresent(),"Input value not present");
				}

			} else if ("permanent".equalsIgnoreCase(targetFields)) {
				if (textbox.isPermanentOutputPresent() == true) {
					Assert.assertEquals(textbox.getPermanentAddressOutput(), textbox.normalizeString(permanentAddress),
							"Value mismatch: " + permanentAddress);
				} else { 
					Assert.assertTrue(textbox.isPermanentOutputPresent(),"Input value not present");
				} 
			}

			else {
				System.out.println("Unknown traget: " + targetFields);
			}
		}

		case "invalid" -> {
			if ("fullname".equalsIgnoreCase(targetFields)) {
				Assert.assertFalse(textbox.isOutputSectionPresent(), "Output section not empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isNameOutputPresent(), "Invalid value for name: " +name);
				}
			}

			else if ("email".equalsIgnoreCase(targetFields)) {
				Assert.assertFalse(textbox.isOutputSectionPresent(), "Output section not empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isEmailOutputPresent(), "Invalid value for Email: "+email);
				}
			}

			else if ("current".equalsIgnoreCase(targetFields)) {
				Assert.assertFalse(textbox.isOutputSectionPresent(), "Output section not empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isCurrentOutputPresent(),
							"Invalid value for current address: "+currentAddress);
				}
			} else if ("permanent".equalsIgnoreCase(targetFields)) {
				Assert.assertFalse(textbox.isOutputSectionPresent(), "Output section not empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isPermanentOutputPresent(),
							"Invalid value for premanent address: "+permanentAddress); 

				}
			}
			
			else {
				System.out.println("Unknown traget: " + targetFields);
			}
		}
		
		case "blank" -> {
			if ("fullname".equalsIgnoreCase(targetFields)) {
				Assert.assertTrue(textbox.isOutputSectionPresent(), "Output section is empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isNameOutputPresent(), "Name field expected empty, value: "+name);
				}
			}

			else if ("email".equalsIgnoreCase(targetFields)) {
				Assert.assertFalse(textbox.isOutputSectionPresent(), "Output section not empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isEmailOutputPresent(), "Email field expected empty, value: "+email);
				}
			}

			else if ("current".equalsIgnoreCase(targetFields)) {
				Assert.assertTrue(textbox.isOutputSectionPresent(), "Output section is empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isCurrentOutputPresent(),
							"Current Address field expected empty, value: "+currentAddress);
				}
			}

			else if ("permanent".equalsIgnoreCase(targetFields)) {
				Assert.assertTrue(textbox.isOutputSectionPresent(), "Output section is empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isPermanentOutputPresent(),
							"Permanent Address field expected empty, value: "+permanentAddress); 
				}
			}

			else if ("both address".equalsIgnoreCase(targetFields)) {
				Assert.assertTrue(textbox.isOutputSectionPresent(), "Output section is empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isCurrentOutputPresent() && textbox.isPermanentOutputPresent(),
							"Both address fields expected empty, value: "+currentAddress+", "+permanentAddress);
				}
			}
 
			else if ("excluding email".equalsIgnoreCase(targetFields)) {
				Assert.assertTrue(textbox.isOutputSectionPresent(), "Output section is empty");
				if (textbox.isOutputSectionPresent() == true) {
					Assert.assertFalse(textbox.isCurrentOutputPresent() && textbox.isPermanentOutputPresent()
							&& textbox.isNameOutputPresent(), "Values: "+name+", "+email+", "+","+currentAddress+", "+permanentAddress+" are present");
				}
			}

			else {
				throw new IllegalArgumentException("Unknown Traget: " + targetFields);
			}
		}

		default -> throw new IllegalArgumentException("Unknown scenario type: " + scenarioType);
		}

	}
}
