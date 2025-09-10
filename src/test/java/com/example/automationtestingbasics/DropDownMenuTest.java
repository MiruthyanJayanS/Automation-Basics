package com.example.automationtestingbasics;
import java.io.IOException;
import java.util.Arrays;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.example.automationtestingbasics.base.BaseTest;
import com.example.automationtestingbasics.pages.DropDownMenuModule;
import com.example.automationtestingbasics.utils.ScreenshotUtil;

public class DropDownMenuTest extends BaseTest {
    private DropDownMenuModule userPage;
    @BeforeClass
    public void initPageObjects() {
        userPage = new DropDownMenuModule(driver);
    }
	@Test
	public void testSelectCountryColorAndAnimal() {
		test = extent.createTest("Dropdowns Test - Country, Color, Animals");
		
		
        driver.get("https://testautomationpractice.blogspot.com/");

		// Select a country 
		userPage.selectCountryByVisibleText("India");
		test.log(Status.PASS, "Selected country: India");
		
		// Select multiple colors
		userPage.selectColorsByVisibleText(Arrays.asList("Red", "Green", "White"));
		test.log(Status.PASS, "Selected colors: Red, Green, White");

		// Select multiple animals
		userPage.selectAnimalsByVisibleText(Arrays.asList("Cat", "Dog", "Elephant"));
		test.log(Status.PASS, "Selected animals: Cat, Dog, Elephant");
		
		try {
            String path = ScreenshotUtil.takeScreenshot(driver, "DropDownMenu Captured");
            test.log(Status.INFO, "Screenshot saved at: " + path);
        } catch (IOException e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
	}
}

