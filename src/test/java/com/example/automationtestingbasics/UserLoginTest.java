package com.example.automationtestingbasics;

import com.aventstack.extentreports.Status;
import com.example.automationtestingbasics.base.BaseTest;
import com.example.automationtestingbasics.pages.UserLoginPage;
import com.example.automationtestingbasics.utils.ScreenshotUtil;

import java.io.IOException;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.example.automationtestingbasics.utils.PropertiesUtil;
//other imports

public class UserLoginTest extends BaseTest {
 private UserLoginPage userPage;
 private PropertiesUtil propUtil;

 @BeforeClass
 public void initPageObjects() throws IOException {
     userPage = new UserLoginPage(driver);
     propUtil = new PropertiesUtil("src/test/resources/testdata/userlogin.properties");
 }

 @Test
 public void testFormSubmission() {
     test = extent.createTest("Form Submission Test");
     driver.get("https://testautomationpractice.blogspot.com/");

     userPage.enterName(propUtil.getProperty("name"));
     test.log(Status.INFO, "Entered Name");

     userPage.enterEmail(propUtil.getProperty("email"));
     test.log(Status.INFO, "Entered Email");

     userPage.enterAddress(propUtil.getProperty("address"));
     test.log(Status.INFO, "Entered Address");

     userPage.enterPhone(propUtil.getProperty("phone"));
     test.log(Status.INFO, "Entered Phone Number");

     try {
         String path = ScreenshotUtil.takeScreenshot(driver, "UserLogin Captured");
         test.log(Status.INFO, "Screenshot saved at: " + path);
     } catch (IOException e) {
         test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
     }
 }
}
