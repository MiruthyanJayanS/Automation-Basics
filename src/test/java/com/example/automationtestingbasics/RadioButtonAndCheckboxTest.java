package com.example.automationtestingbasics;

import com.aventstack.extentreports.Status;
import com.example.automationtestingbasics.base.BaseTest;
import com.example.automationtestingbasics.pages.RadioButtonAndCheckBoxModule;
import com.example.automationtestingbasics.utils.ScreenshotUtil;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.Arrays;

public class RadioButtonAndCheckboxTest extends BaseTest {
    private RadioButtonAndCheckBoxModule userPage;
    @BeforeClass
    public void initPageObjects() {
        userPage = new RadioButtonAndCheckBoxModule(driver);
    }
    @Test
    public void testSelectGenderRadioButton() {
        test = extent.createTest("Radio Button Test - Select Gender");

        driver.get("https://testautomationpractice.blogspot.com/");
        
        userPage.selectGender("male");
        
        WebElement element = driver.findElement(By.id("male"));
        Actions actions = new Actions(driver);
        actions.moveToElement(element).sendKeys(Keys.PAGE_DOWN).perform();
        
        test.log(Status.PASS, "Selected gender radio button: male");
        
        try {
            String path = ScreenshotUtil.takeScreenshot(driver, "Radio Buttons");
            test.log(Status.INFO, "Screenshot saved at: " + path);
        } catch (IOException e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
    }

    @Test
    public void testSelectDaysCheckboxes() {
        test = extent.createTest("Checkbox Test - Select Days");
        driver.get("https://testautomationpractice.blogspot.com/");
        
        
        userPage.selectCheckboxesByIds(Arrays.asList("monday", "wednesday", "friday"));
        
        WebElement element = driver.findElement(By.cssSelector("input.form-check-input[type='checkbox']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(element).sendKeys(Keys.PAGE_DOWN).perform();
        
        test.log(Status.PASS, "Selected checkboxes for days: Monday, Wednesday, Friday");
        
        try {
            String path = ScreenshotUtil.takeScreenshot(driver, "Checkbox");
            test.log(Status.INFO, "Screenshot saved at: " + path);
        } catch (IOException e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
    }
}
