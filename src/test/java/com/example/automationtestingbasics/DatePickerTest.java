package com.example.automationtestingbasics;

import com.aventstack.extentreports.Status;
import com.example.automationtestingbasics.base.BaseTest;
import com.example.automationtestingbasics.pages.DatePicker;
import com.example.automationtestingbasics.utils.ScreenshotUtil;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DatePickerTest extends BaseTest {
    private DatePicker userPage;
    @BeforeClass
    public void initPageObjects() {
        userPage = new DatePicker(driver);
    }
    @Test
    public void testDateRangeSelection() {
        test = extent.createTest("Date Picker Test - Select Date Range");

        driver.get("https://testautomationpractice.blogspot.com/");

        String startDate = "02/09/2020";  // dd/MM/yyyy
        String endDate = "09/09/2021";    // dd/MM/yyyy

        String startDate1 = "02/09/2020"; // mm/dd/yyyy for first date picker
        String endDate1 = "09/21/2021";   // mm/dd/yyyy for second date picker

        userPage.setDatePicker1(startDate1);
        test.log(Status.PASS, "Set Date Picker 1 (mm/dd/yyyy): " + startDate1);

        userPage.setDatePicker2(endDate1);
        test.log(Status.PASS, "Set Date Picker 2 (mm/dd/yyyy): " + endDate1);

        userPage.setStartDate(startDate);
        test.log(Status.PASS, "Set start date (dd/MM/yyyy): " + startDate);

        userPage.setEndDate(endDate);
        test.log(Status.PASS, "Set end date (dd/MM/yyyy): " + endDate);

        userPage.clickSubmit();
        test.log(Status.PASS, "Clicked submit button");

        try {
            String path = ScreenshotUtil.takeScreenshot(driver, "Dates_Assigned");
            test.log(Status.INFO, "Screenshot saved at: " + path);
        } catch (IOException e) {
            test.log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
    }
}
