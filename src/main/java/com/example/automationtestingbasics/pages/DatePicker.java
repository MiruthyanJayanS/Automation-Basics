package com.example.automationtestingbasics.pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePicker {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "start-date")
    WebElement startDateInput;

    @FindBy(id = "end-date")
    WebElement endDateInput;

    @FindBy(css = "button.submit-btn")
    WebElement submitButton;

    @FindBy(id = "datepicker")
    WebElement datePicker1Input;

    @FindBy(id = "txtDate")
    WebElement datePicker2Input;

    public DatePicker(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void setStartDate(String date) {
        wait.until(ExpectedConditions.visibilityOf(startDateInput));
        startDateInput.clear();
        startDateInput.sendKeys(date);
    }

    public void setEndDate(String date) {
        wait.until(ExpectedConditions.visibilityOf(endDateInput));
        endDateInput.clear();
        endDateInput.sendKeys(date);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.visibilityOf(submitButton));
        try {
            // Try normal Selenium click
            wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        } catch (Exception e) {
            // Fallback to JavaScript click if intercepted
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
        }
    }

    public void setDatePicker1(String date) {
        wait.until(ExpectedConditions.visibilityOf(datePicker1Input));
        datePicker1Input.clear();
        datePicker1Input.sendKeys(date);
    }

    public void setDatePicker2(String date) {
        wait.until(ExpectedConditions.visibilityOf(datePicker2Input));

        // Directly set value using JavaScript (field is readonly)
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].value = arguments[1];", datePicker2Input, date
        );

        // Trigger change event if needed
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].dispatchEvent(new Event('change'));", datePicker2Input
        );
    }
}
