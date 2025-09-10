package com.example.automationtestingbasics;

import com.aventstack.extentreports.Status;
import com.example.automationtestingbasics.base.BaseTest;
import com.example.automationtestingbasics.pages.FileHandling;
import com.example.automationtestingbasics.utils.ScreenshotUtil;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;

public class FileHandlingTest extends BaseTest {
    private FileHandling userPage;
    @BeforeClass
    public void initPageObjects() {
        userPage = new FileHandling(driver);
    }

    @Test
    public void testSingleFileUpload() {
        test = extent.createTest("File Upload Test - Single File");

        driver.get("https://testautomationpractice.blogspot.com/");

        userPage.uploadSingleFile("C:\\Users\\mirut\\eclipse-workspace\\AutomationTestingBasics\\src\\main\\resources\\tableConvert.com_lpmfvr.xlsx");
        test.log(Status.PASS, "Selected single file: file1.txt");

        userPage.clickSingleFileUploadButton();
        test.log(Status.PASS, "Clicked Upload Single File button");

        try {
            String path = ScreenshotUtil.takeScreenshot(driver, "SingleFileUpload");
            test.log(Status.INFO, "Screenshot saved at: " + path);
        } catch (IOException e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
    }

    @Test
    public void testMultipleFileUpload() {
        test = extent.createTest("File Upload Test - Multiple Files");

        driver.get("https://testautomationpractice.blogspot.com/");

        userPage.uploadMultipleFiles(Arrays.asList(
            "C:\\Users\\mirut\\eclipse-workspace\\AutomationTestingBasics\\src\\main\\resources\\tableConvert.com_lpmfvr.xlsx",
            "C:\\Users\\mirut\\eclipse-workspace\\AutomationTestingBasics\\src\\main\\resources\\tableConvert.com_nqkyjc.xlsx"
        ));
        test.log(Status.PASS, "Selected multiple files: file1.txt, file2.txt");

        userPage.clickMultipleFilesUploadButton();

        try {
            String path = ScreenshotUtil.takeScreenshot(driver, "MultipleFilesUpload_After");
            test.log(Status.INFO, "Screenshot after upload saved at: " + path);
        } catch (IOException e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }

        test.log(Status.PASS, "Clicked Upload Multiple Files button");
    }
}
